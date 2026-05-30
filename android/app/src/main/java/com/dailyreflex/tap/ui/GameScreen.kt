package com.dailyreflex.tap.ui

import android.content.Intent
import android.view.HapticFeedbackConstants
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dailyreflex.tap.R
import com.dailyreflex.tap.feedback.SoundFeedback
import com.dailyreflex.tap.game.CelebrationType
import com.dailyreflex.tap.game.ReflexPhase
import com.dailyreflex.tap.game.ReflexUiState
import com.dailyreflex.tap.game.ReflexViewModel
import com.dailyreflex.tap.review.ReviewPromptManager
import com.dailyreflex.tap.share.ShareScoreImage

@Composable
fun GameRoute(
    viewModel: ReflexViewModel,
    adsCallbacks: GameAdsCallbacks,
    soundFeedback: SoundFeedback,
    reviewPromptManager: ReviewPromptManager,
    onBackToMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.refreshBest()
        viewModel.startRound()
    }
    GameScreen(
        state = state,
        onTap = { viewModel.onScreenTap() },
        onPlayAgain = {
            adsCallbacks.onPlayAgain(state.roundsThisSession) {
                viewModel.playAgain()
            }
        },
        onWatchRewarded = { fromTooEarly ->
            adsCallbacks.onShowRewarded {
                if (fromTooEarly) viewModel.retryAfterRewarded()
                else viewModel.playAgainAfterReward()
            }
        },
        canShowRewarded = adsCallbacks.canShowRewarded,
        onBackToMenu = onBackToMenu,
        soundFeedback = soundFeedback,
        reviewPromptManager = reviewPromptManager,
        onReviewHandled = { viewModel.clearReviewPromptRequest() },
        modifier = modifier
    )
}

data class GameAdsCallbacks(
    val canShowRewarded: Boolean,
    val onPlayAgain: (roundsCompleted: Int, continuePlay: () -> Unit) -> Unit,
    val onShowRewarded: (onReward: () -> Unit) -> Unit
)

@Composable
fun GameScreen(
    state: ReflexUiState,
    onTap: () -> Unit,
    onPlayAgain: () -> Unit,
    onWatchRewarded: (fromTooEarly: Boolean) -> Unit,
    canShowRewarded: Boolean,
    onBackToMenu: () -> Unit,
    soundFeedback: SoundFeedback,
    reviewPromptManager: ReviewPromptManager,
    onReviewHandled: () -> Unit,
    modifier: Modifier = Modifier
) {
    val themeColors = colorsForTheme(state.appTheme)
    val bg = rememberAnimatedGameBackground(state.phase, themeColors)
    val context = LocalContext.current
    val view = LocalView.current
    val tapEnabled = state.phase == ReflexPhase.Waiting || state.phase == ReflexPhase.Signal

    LaunchedEffect(state.phase, state.lastReactionMs, state.newAchievementUnlocks) {
        when (state.phase) {
            ReflexPhase.Signal -> soundFeedback.playGreenReady()
            ReflexPhase.TooEarly -> soundFeedback.playTooEarly(view)
            ReflexPhase.Result -> {
                if (state.lastReactionMs != null) {
                    if (state.newAchievementUnlocks.isNotEmpty()) {
                        soundFeedback.playAchievementUnlock()
                        @Suppress("DEPRECATION")
                        (context as? android.app.Activity)?.window?.decorView?.performHapticFeedback(
                            HapticFeedbackConstants.CONFIRM
                        )
                    } else if (state.celebration == CelebrationType.NewBest) {
                        soundFeedback.playNewBest(view)
                        @Suppress("DEPRECATION")
                        (context as? android.app.Activity)?.window?.decorView?.performHapticFeedback(
                            HapticFeedbackConstants.CONFIRM
                        )
                    } else {
                        soundFeedback.playResult()
                    }
                }
            }
            else -> Unit
        }
    }

    LaunchedEffect(state.requestReviewPrompt) {
        if (state.requestReviewPrompt) {
            reviewPromptManager.maybeShow(state.roundsThisSession)
            onReviewHandled()
        }
    }

    var successBurst by remember { mutableIntStateOf(0) }
    var earlyBurst by remember { mutableIntStateOf(0) }
    LaunchedEffect(state.phase, state.lastReactionMs) {
        when (state.phase) {
            ReflexPhase.Result -> if (state.lastReactionMs != null) successBurst++
            ReflexPhase.TooEarly -> earlyBurst++
            else -> Unit
        }
    }

    val roundLabel = if (state.phase == ReflexPhase.Result) {
        state.roundsThisSession
    } else {
        state.roundsThisSession + 1
    }
    val roundLabelText = stringResource(R.string.round, roundLabel)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bg)
    ) {
        TapFeedbackOverlay(
            phase = state.phase,
            successBurstToken = successBurst,
            tooEarlyBurstToken = earlyBurst,
            ringColor = themeColors.signal,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .then(
                    if (tapEnabled) {
                        Modifier.clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) { onTap() }
                    } else Modifier
                )
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedGameCenterContent(
                state = state,
                roundLabelText = roundLabelText
            )
        }

        AnimatedGameBottomPanel(
            visible = state.phase == ReflexPhase.Result || state.phase == ReflexPhase.TooEarly,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (state.phase == ReflexPhase.Result) {
                    AchievementUnlockBanner(
                        unlocks = state.newAchievementUnlocks,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (state.newAchievementUnlocks.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                    state.ctaPhrase?.let {
                        Text(
                            text = it,
                            color = Color(0xFFE8F5E9),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                    state.motivationHint?.let { hint ->
                        Text(
                            text = hint,
                            color = Color.White.copy(alpha = 0.65f),
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    state.bestReactionMs?.let {
                        Text(
                            stringResource(R.string.best_label, it),
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                    Button(onClick = onPlayAgain) { Text(stringResource(R.string.play_again)) }
                    Spacer(modifier = Modifier.height(8.dp))
                    if (canShowRewarded) {
                        OutlinedButton(onClick = { onWatchRewarded(false) }) {
                            Text(stringResource(R.string.watch_ad_quick))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    val ms = state.lastReactionMs
                    if (ms != null) {
                        OutlinedButton(
                            onClick = {
                                ShareScoreImage.share(
                                    context = context,
                                    reactionMs = ms,
                                    bestMs = state.bestReactionMs,
                                    streakDays = state.streakDays,
                                    chooserTitle = context.getString(R.string.share_chooser)
                                )
                            }
                        ) { Text(stringResource(R.string.share_image)) }
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = {
                                val share = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_text, ms))
                                }
                                context.startActivity(
                                    Intent.createChooser(share, context.getString(R.string.share_chooser))
                                )
                            }
                        ) { Text(stringResource(R.string.share_score)) }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    OutlinedButton(onClick = onBackToMenu) { Text(stringResource(R.string.menu)) }
                } else if (state.phase == ReflexPhase.TooEarly) {
                    state.ctaPhrase?.let { nudge ->
                        Text(
                            text = nudge,
                            color = Color(0xFFFFE0B2),
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                    if (canShowRewarded) {
                        OutlinedButton(onClick = { onWatchRewarded(true) }) {
                            Text(stringResource(R.string.watch_ad_retry))
                        }
                    }
                }
            }
        }
    }
}
