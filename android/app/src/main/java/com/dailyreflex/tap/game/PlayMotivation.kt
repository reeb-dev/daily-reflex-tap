package com.dailyreflex.tap.game

import android.content.res.Resources
import com.dailyreflex.tap.R
import com.dailyreflex.tap.data.AchievementId
import java.util.Locale
import kotlin.random.Random

/**
 * Mensajes contextuales para animar a seguir jugando (menú, resultado, error).
 */
class PlayMotivation(private val res: Resources) {

    fun menuLine(input: MenuMotivationInput): String {
        contextualMenuLine(input)?.let { return it }
        return randomArray(R.array.menu_motivation)
    }

    fun startButtonHint(input: MenuMotivationInput): String {
        if (input.bestReactionMs == null) {
            return res.getString(R.string.motivate_start_first)
        }
        if (!input.dailyChallengeBeatToday()) {
            return res.getString(R.string.motivate_start_daily, input.dailyTargetMs)
        }
        if (input.streakDays > 0) {
            return res.getString(R.string.motivate_start_streak, input.streakDays)
        }
        return res.getString(R.string.motivate_start_generic)
    }

    fun resultCta(input: ResultMotivationInput): String {
        contextualResultCta(input)?.let { return it }
        if (input.bestReactionMs == null) return res.getString(R.string.cta_one_more)
        val template = randomArray(R.array.phrases_cta)
        return formatIfNeeded(template, input.bestReactionMs)
    }

    fun resultHint(input: ResultMotivationInput): String? = contextualResultHint(input)

    fun tooEarlyNudge(): String = randomArray(R.array.phrases_too_early_encourage)

    private fun contextualMenuLine(input: MenuMotivationInput): String? {
        if (input.bestReactionMs == null) {
            return res.getString(R.string.motivate_menu_first_record)
        }
        if (!input.dailyChallengeBeatToday()) {
            val best = input.dailyBestMs
            return if (best != null) {
                res.getString(R.string.motivate_menu_daily_close, input.dailyTargetMs, best)
            } else {
                res.getString(R.string.motivate_menu_daily, input.dailyTargetMs)
            }
        }
        if (input.streakDays >= 2 && !input.playedToday()) {
            return res.getString(R.string.motivate_menu_streak_risk, input.streakDays)
        }
        if (input.streakDays in 1..2 && !isUnlocked(input, AchievementId.STREAK_3)) {
            return res.getString(R.string.motivate_menu_streak_goal, (3 - input.streakDays).coerceAtLeast(1))
        }
        nearestAchievementHint(input.totalRoundsPlayed, input.unlockedKeys, forMenu = true)?.let { return it }
        val locked = AchievementId.all.size - input.unlockedCount()
        if (locked >= 4) {
            return res.getString(R.string.motivate_menu_trophies, locked)
        }
        return null
    }

    private fun contextualResultCta(input: ResultMotivationInput): String? {
        if (!input.dailyChallengeBeat && input.reactionMs > input.dailyTargetMs) {
            val gap = input.reactionMs - input.dailyTargetMs
            if (gap <= 80) {
                return res.getString(R.string.motivate_result_daily_close, input.dailyTargetMs, gap)
            }
            return res.getString(R.string.motivate_result_daily, input.dailyTargetMs)
        }
        if (input.dailyChallengeBeat) {
            return res.getString(R.string.motivate_result_daily_done)
        }
        val sessionLeft = 5 - input.roundsThisSession
        if (sessionLeft in 1..2 && !isUnlocked(input, AchievementId.SESSION_5)) {
            return if (sessionLeft == 1) {
                res.getString(R.string.motivate_result_session_one)
            } else {
                res.getString(R.string.motivate_result_session_two)
            }
        }
        val milestoneLeft = 5 - input.roundsThisSession
        if (milestoneLeft in 1..2) {
            return res.getString(R.string.motivate_result_milestone, milestoneLeft)
        }
        input.bestReactionMs?.let { best ->
            if (input.reactionMs > best && input.reactionMs - best <= 40) {
                return res.getString(R.string.motivate_result_near_best, best)
            }
        }
        return null
    }

    private fun contextualResultHint(input: ResultMotivationInput): String? {
        val roundsLeft10 = 10 - input.totalRoundsPlayed
        if (roundsLeft10 in 1..3 && !isUnlocked(input, AchievementId.ROUNDS_10)) {
            return res.getString(R.string.motivate_hint_rounds_total, roundsLeft10)
        }
        input.bestReactionMs?.let { best ->
            if (!isUnlocked(input, AchievementId.FAST_300) && best > 300) {
                return res.getString(R.string.motivate_hint_fast_300)
            }
            if (!isUnlocked(input, AchievementId.FAST_200) && best in 201..250) {
                return res.getString(R.string.motivate_hint_fast_200)
            }
        }
        if (input.unlockedCount() < AchievementId.all.size) {
            return res.getString(
                R.string.motivate_hint_achievements,
                AchievementId.all.size - input.unlockedCount()
            )
        }
        return null
    }

    private fun nearestAchievementHint(
        totalRounds: Int,
        unlockedKeys: Set<String>,
        forMenu: Boolean
    ): String? {
        if (AchievementId.FIRST_ROUND.storageKey !in unlockedKeys && totalRounds == 0) {
            return res.getString(R.string.motivate_menu_first_round)
        }
        if (AchievementId.ROUNDS_10.storageKey !in unlockedKeys) {
            val left = 10 - totalRounds
            if (left in 1..4) {
                return res.getString(R.string.motivate_menu_rounds_left, left)
            }
        }
        if (forMenu && AchievementId.ROUNDS_50.storageKey !in unlockedKeys) {
            val left = 50 - totalRounds
            if (left in 1..8) {
                return res.getString(R.string.motivate_menu_rounds_50, left)
            }
        }
        return null
    }

    private fun isUnlocked(input: ResultMotivationInput, id: AchievementId): Boolean =
        id.storageKey in input.unlockedKeys

    private fun isUnlocked(input: MenuMotivationInput, id: AchievementId): Boolean =
        id.storageKey in input.unlockedKeys

    private fun MenuMotivationInput.unlockedCount(): Int =
        AchievementId.all.count { it.storageKey in unlockedKeys }

    private fun ResultMotivationInput.unlockedCount(): Int =
        AchievementId.all.count { it.storageKey in unlockedKeys }

    private fun randomArray(arrayId: Int): String {
        val arr = res.getStringArray(arrayId)
        return arr[Random.nextInt(arr.size)]
    }

    private fun formatIfNeeded(template: String, ms: Int): String {
        return if (template.contains("%1")) {
            String.format(Locale.getDefault(), template, ms)
        } else {
            template
        }
    }
}

data class MenuMotivationInput(
    val bestReactionMs: Int?,
    val streakDays: Int,
    val dailyTargetMs: Int,
    val dailyBestMs: Int?,
    val totalRoundsPlayed: Int,
    val unlockedKeys: Set<String>
) {
    fun dailyChallengeBeatToday(): Boolean {
        val best = dailyBestMs ?: return false
        return best <= dailyTargetMs
    }

    fun playedToday(): Boolean = dailyBestMs != null
}

data class ResultMotivationInput(
    val reactionMs: Int,
    val bestReactionMs: Int?,
    val roundsThisSession: Int,
    val totalRoundsPlayed: Int,
    val dailyTargetMs: Int,
    val dailyChallengeBeat: Boolean,
    val unlockedKeys: Set<String>
)
