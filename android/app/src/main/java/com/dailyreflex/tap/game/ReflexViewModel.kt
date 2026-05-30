package com.dailyreflex.tap.game

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dailyreflex.tap.DailyReflexApplication
import com.dailyreflex.tap.R
import com.dailyreflex.tap.data.AchievementEvaluator
import com.dailyreflex.tap.data.AchievementId
import com.dailyreflex.tap.data.AchievementRoundContext
import com.dailyreflex.tap.data.AppThemeKind
import com.dailyreflex.tap.data.ScoreRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

data class ReflexUiState(
    val phase: ReflexPhase = ReflexPhase.Waiting,
    val lastReactionMs: Int? = null,
    val bestReactionMs: Int? = null,
    val roundsThisSession: Int = 0,
    val statusMessage: String = "Wait for green…",
    val hookPhrase: String? = null,
    val celebration: CelebrationType = CelebrationType.None,
    val celebrationEmoji: String? = null,
    val ctaPhrase: String? = null,
    val streakDays: Int = 0,
    val dailyChallengeTargetMs: Int = 200,
    val dailyBestMs: Int? = null,
    val dailyChallengeBeat: Boolean = false,
    val localLeaderboard: List<Int> = emptyList(),
    val appTheme: AppThemeKind = AppThemeKind.CLASSIC,
    val requestReviewPrompt: Boolean = false,
    val totalRoundsPlayed: Int = 0,
    val unlockedAchievementKeys: Set<String> = emptySet(),
    val newAchievementUnlocks: List<AchievementId> = emptyList(),
    val motivationHint: String? = null
)

class ReflexViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application
    private val analytics = (application as DailyReflexApplication).analytics
    private val phrases = RetentionPhrases(application.resources)
    private val motivation = PlayMotivation(application.resources)
    private val scoreRepo = ScoreRepository(application)
    private var signalShownAtMs: Long = 0L
    private var waitJob: Job? = null
    private var tooEarlyJob: Job? = null

    private val _uiState = MutableStateFlow(buildMetaState())
    val uiState: StateFlow<ReflexUiState> = _uiState.asStateFlow()

    fun onSessionStarted() {
        scoreRepo.incrementSessionCount()
        refreshMeta()
    }

    fun setTheme(theme: AppThemeKind) {
        scoreRepo.setAppTheme(theme)
        _uiState.update { it.copy(appTheme = theme) }
    }

    fun clearReviewPromptRequest() {
        _uiState.update { it.copy(requestReviewPrompt = false) }
    }

    fun startRound(shortWait: Boolean = false) {
        waitJob?.cancel()
        _uiState.update {
            it.copy(
                phase = ReflexPhase.Waiting,
                statusMessage = app.getString(R.string.game_wait),
                hookPhrase = phrases.waiting(),
                celebration = CelebrationType.None,
                celebrationEmoji = null,
                ctaPhrase = null,
                motivationHint = null,
                requestReviewPrompt = false,
                newAchievementUnlocks = emptyList()
            )
        }
        val delayMs = if (shortWait) {
            Random.nextLong(400L, 800L)
        } else {
            Random.nextLong(MIN_WAIT_MS, MAX_WAIT_MS)
        }
        waitJob = viewModelScope.launch {
            delay(delayMs)
            signalShownAtMs = System.currentTimeMillis()
            _uiState.update {
                it.copy(
                    phase = ReflexPhase.Signal,
                    statusMessage = app.getString(R.string.game_tap),
                    hookPhrase = null
                )
            }
        }
    }

    fun onScreenTap() {
        when (_uiState.value.phase) {
            ReflexPhase.Waiting -> {
                waitJob?.cancel()
                _uiState.update {
                    it.copy(
                        phase = ReflexPhase.TooEarly,
                        statusMessage = app.getString(R.string.game_too_early),
                        hookPhrase = phrases.tooEarly(),
                        celebration = CelebrationType.None,
                        celebrationEmoji = null,
                        ctaPhrase = motivation.tooEarlyNudge(),
                        motivationHint = null
                    )
                }
                tooEarlyJob?.cancel()
                tooEarlyJob = viewModelScope.launch {
                    delay(900)
                    startRound()
                }
            }
            ReflexPhase.Signal -> {
                val reaction = (System.currentTimeMillis() - signalShownAtMs).toInt().coerceAtLeast(1)
                val previousBest = scoreRepo.getBestReactionMs()
                val isNewBest = previousBest == null || reaction < previousBest
                scoreRepo.recordRoundComplete(reaction)
                val totalRounds = scoreRepo.incrementTotalRounds()
                analytics.logRoundComplete(reaction)
                val newBest = scoreRepo.getBestReactionMs()
                val newRounds = _uiState.value.roundsThisSession + 1
                val dailyBeat = scoreRepo.isDailyChallengeBeatToday(reaction)
                val newUnlocks = AchievementEvaluator.evaluateAndUnlock(
                    scoreRepo,
                    AchievementRoundContext(
                        reactionMs = reaction,
                        isNewBest = isNewBest,
                        roundsThisSession = newRounds,
                        totalRoundsPlayed = totalRounds,
                        streakDays = scoreRepo.getStreakDays(),
                        dailyChallengeBeat = dailyBeat
                    )
                )
                val celebration = phrases.resolveCelebration(
                    reactionMs = reaction,
                    previousBest = previousBest,
                    newBestAfterSave = newBest,
                    roundsCompleted = newRounds,
                    isNewBest = isNewBest
                )
                val hook = when (celebration) {
                    CelebrationType.Milestone5,
                    CelebrationType.Milestone10,
                    CelebrationType.Milestone25 -> phrases.milestone(newRounds)
                        ?: phrases.forResult(reaction, isNewBest)
                    CelebrationType.NewBest -> phrases.newBest(reaction)
                    else -> phrases.forResult(reaction, isNewBest)
                }
                val showReview = scoreRepo.shouldShowReviewPrompt(newRounds)
                val resultMotivation = ResultMotivationInput(
                    reactionMs = reaction,
                    bestReactionMs = newBest,
                    roundsThisSession = newRounds,
                    totalRoundsPlayed = totalRounds,
                    dailyTargetMs = scoreRepo.getDailyChallengeTargetMs(),
                    dailyChallengeBeat = dailyBeat,
                    unlockedKeys = scoreRepo.getUnlockedAchievementKeys()
                )
                _uiState.update { current ->
                    buildMetaState().copy(
                        appTheme = current.appTheme,
                        phase = ReflexPhase.Result,
                        lastReactionMs = reaction,
                        bestReactionMs = newBest,
                        roundsThisSession = newRounds,
                        statusMessage = app.getString(R.string.game_ms, reaction),
                        hookPhrase = hook,
                        celebration = celebration,
                        celebrationEmoji = null,
                        ctaPhrase = motivation.resultCta(resultMotivation),
                        motivationHint = motivation.resultHint(resultMotivation),
                        dailyChallengeBeat = dailyBeat,
                        requestReviewPrompt = showReview,
                        totalRoundsPlayed = totalRounds,
                        unlockedAchievementKeys = scoreRepo.getUnlockedAchievementKeys(),
                        newAchievementUnlocks = newUnlocks
                    )
                }
            }
            ReflexPhase.TooEarly, ReflexPhase.Result -> Unit
        }
    }

    fun clearAchievementUnlocks() {
        _uiState.update { it.copy(newAchievementUnlocks = emptyList()) }
    }

    fun playAgain() {
        clearAchievementUnlocks()
        startRound(shortWait = false)
    }

    fun playAgainAfterReward() {
        clearAchievementUnlocks()
        startRound(shortWait = true)
    }

    fun retryAfterRewarded() {
        clearAchievementUnlocks()
        tooEarlyJob?.cancel()
        startRound(shortWait = true)
    }

    fun refreshBest() {
        refreshMeta()
    }

    fun resetSession() {
        waitJob?.cancel()
        val theme = _uiState.value.appTheme
        _uiState.update {
            buildMetaState().copy(
                appTheme = theme,
                phase = ReflexPhase.Waiting,
                lastReactionMs = null,
                roundsThisSession = 0,
                statusMessage = app.getString(R.string.game_wait),
                hookPhrase = null,
                celebration = CelebrationType.None,
                celebrationEmoji = null,
                ctaPhrase = null,
                motivationHint = null,
                requestReviewPrompt = false,
                newAchievementUnlocks = emptyList()
            )
        }
    }

    fun menuMotivationInput(): MenuMotivationInput = MenuMotivationInput(
        bestReactionMs = scoreRepo.getBestReactionMs(),
        streakDays = scoreRepo.getStreakDays(),
        dailyTargetMs = scoreRepo.getDailyChallengeTargetMs(),
        dailyBestMs = scoreRepo.getDailyBestMs(),
        totalRoundsPlayed = scoreRepo.getTotalRoundsPlayed(),
        unlockedKeys = scoreRepo.getUnlockedAchievementKeys()
    )

    private fun refreshMeta() {
        _uiState.update { current ->
            buildMetaState().copy(
                appTheme = current.appTheme,
                phase = current.phase,
                lastReactionMs = current.lastReactionMs,
                roundsThisSession = current.roundsThisSession,
                statusMessage = current.statusMessage,
                hookPhrase = current.hookPhrase,
                celebration = current.celebration,
                celebrationEmoji = current.celebrationEmoji,
                ctaPhrase = current.ctaPhrase,
                motivationHint = current.motivationHint,
                requestReviewPrompt = current.requestReviewPrompt,
                totalRoundsPlayed = current.totalRoundsPlayed,
                unlockedAchievementKeys = current.unlockedAchievementKeys,
                newAchievementUnlocks = current.newAchievementUnlocks
            )
        }
    }

    private fun buildMetaState(): ReflexUiState = ReflexUiState(
        bestReactionMs = scoreRepo.getBestReactionMs(),
        streakDays = scoreRepo.getStreakDays(),
        dailyChallengeTargetMs = scoreRepo.getDailyChallengeTargetMs(),
        dailyBestMs = scoreRepo.getDailyBestMs(),
        localLeaderboard = scoreRepo.getLocalLeaderboard(),
        appTheme = scoreRepo.getAppTheme(),
        totalRoundsPlayed = scoreRepo.getTotalRoundsPlayed(),
        unlockedAchievementKeys = scoreRepo.getUnlockedAchievementKeys()
    )

    companion object {
        private const val MIN_WAIT_MS = 1_500L
        private const val MAX_WAIT_MS = 4_000L
    }
}
