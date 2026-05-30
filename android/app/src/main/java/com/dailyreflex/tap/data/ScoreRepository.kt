package com.dailyreflex.tap.data

import android.content.Context
import androidx.core.content.edit
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit

class ScoreRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val dateFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    fun getBestReactionMs(): Int? {
        val v = prefs.getInt(KEY_BEST_MS, NO_VALUE)
        return if (v == NO_VALUE) null else v
    }

    fun saveBestIfBetter(reactionMs: Int) {
        val current = getBestReactionMs()
        if (current == null || reactionMs < current) {
            prefs.edit().putInt(KEY_BEST_MS, reactionMs).apply()
        }
    }

    fun recordRoundComplete(reactionMs: Int) {
        saveBestIfBetter(reactionMs)
        updateStreak()
        updateDailyBest(reactionMs)
        addToLocalLeaderboard(reactionMs)
    }

    fun getStreakDays(): Int = prefs.getInt(KEY_STREAK_DAYS, 0).coerceAtLeast(0)

    fun getDailyBestMs(): Int? {
        val today = todayString()
        if (prefs.getString(KEY_DAILY_BEST_DATE, null) != today) return null
        val v = prefs.getInt(KEY_DAILY_BEST_MS, NO_VALUE)
        return if (v == NO_VALUE) null else v
    }

    fun getDailyChallengeTargetMs(): Int {
        val day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return 180 + (day % 100)
    }

    fun isDailyChallengeBeatToday(reactionMs: Int): Boolean {
        val target = getDailyChallengeTargetMs()
        val daily = getDailyBestMs()
        return reactionMs <= target || (daily != null && daily <= target)
    }

    fun getLocalLeaderboard(): List<Int> {
        val raw = prefs.getString(KEY_LEADERBOARD, "") ?: return emptyList()
        return raw.split(",")
            .mapNotNull { it.trim().toIntOrNull() }
            .sorted()
            .take(MAX_LEADERBOARD)
    }

    fun getAppTheme(): AppThemeKind = AppThemeKind.fromKey(prefs.getString(KEY_THEME, null))

    fun setAppTheme(theme: AppThemeKind) {
        prefs.edit { putString(KEY_THEME, theme.storageKey) }
    }

    fun incrementSessionCount(): Int {
        val next = prefs.getInt(KEY_SESSION_COUNT, 0) + 1
        prefs.edit().putInt(KEY_SESSION_COUNT, next).apply()
        return next
    }

    fun getSessionCount(): Int = prefs.getInt(KEY_SESSION_COUNT, 0)

    fun getTotalRoundsPlayed(): Int = prefs.getInt(KEY_TOTAL_ROUNDS, 0)

    fun incrementTotalRounds(): Int {
        val next = getTotalRoundsPlayed() + 1
        prefs.edit().putInt(KEY_TOTAL_ROUNDS, next).apply()
        return next
    }

    fun shouldShowReviewPrompt(roundsThisSession: Int): Boolean {
        val last = prefs.getLong(KEY_LAST_REVIEW_PROMPT_MS, 0L)
        val cooldownOk = System.currentTimeMillis() - last > REVIEW_COOLDOWN_MS
        val sessionsOk = getSessionCount() >= MIN_SESSIONS_FOR_REVIEW
        val roundsOk = getTotalRoundsPlayed() >= MIN_ROUNDS_FOR_REVIEW ||
            roundsThisSession >= MIN_ROUNDS_SESSION_REVIEW
        return cooldownOk && sessionsOk && roundsOk
    }

    fun markReviewPromptShown() {
        prefs.edit().putLong(KEY_LAST_REVIEW_PROMPT_MS, System.currentTimeMillis()).apply()
    }

    fun getUnlockedAchievementKeys(): Set<String> =
        prefs.getStringSet(KEY_ACHIEVEMENTS, emptySet())?.toSet() ?: emptySet()

    fun isAchievementUnlocked(key: String): Boolean = key in getUnlockedAchievementKeys()

    /** @return true si se desbloqueó por primera vez */
    fun unlockAchievement(key: String): Boolean {
        if (isAchievementUnlocked(key)) return false
        val updated = getUnlockedAchievementKeys().toMutableSet()
        updated.add(key)
        prefs.edit { putStringSet(KEY_ACHIEVEMENTS, updated) }
        return true
    }

    private fun updateStreak() {
        val today = todayString()
        val last = prefs.getString(KEY_LAST_PLAY_DATE, null)
        val current = getStreakDays()
        when {
            last == today -> return
            last == null -> prefs.edit().putInt(KEY_STREAK_DAYS, 1).putString(KEY_LAST_PLAY_DATE, today).apply()
            else -> {
                val days = daysBetween(last, today)
                val newStreak = if (days == 1L) current + 1 else 1
                prefs.edit()
                    .putInt(KEY_STREAK_DAYS, newStreak)
                    .putString(KEY_LAST_PLAY_DATE, today)
                    .apply()
            }
        }
    }

    private fun daysBetween(from: String, to: String): Long {
        val a = dateFmt.parse(from) ?: return Long.MAX_VALUE
        val b = dateFmt.parse(to) ?: return Long.MAX_VALUE
        return TimeUnit.MILLISECONDS.toDays(b.time - a.time)
    }

    private fun updateDailyBest(reactionMs: Int) {
        val today = todayString()
        val storedDate = prefs.getString(KEY_DAILY_BEST_DATE, null)
        val storedMs = if (storedDate == today) prefs.getInt(KEY_DAILY_BEST_MS, NO_VALUE) else NO_VALUE
        if (storedMs == NO_VALUE || reactionMs < storedMs) {
            prefs.edit()
                .putString(KEY_DAILY_BEST_DATE, today)
                .putInt(KEY_DAILY_BEST_MS, reactionMs)
                .apply()
        }
    }

    private fun addToLocalLeaderboard(reactionMs: Int) {
        val list = (getLocalLeaderboard() + reactionMs).sorted().take(MAX_LEADERBOARD)
        prefs.edit().putString(KEY_LEADERBOARD, list.joinToString(",")).apply()
    }

    private fun todayString(): String = dateFmt.format(Calendar.getInstance().time)

    companion object {
        private const val PREFS_NAME = "daily_reflex_scores"
        private const val KEY_BEST_MS = "best_reaction_ms"
        private const val KEY_STREAK_DAYS = "streak_days"
        private const val KEY_LAST_PLAY_DATE = "last_play_date"
        private const val KEY_DAILY_BEST_MS = "daily_best_ms"
        private const val KEY_DAILY_BEST_DATE = "daily_best_date"
        private const val KEY_LEADERBOARD = "local_leaderboard"
        private const val KEY_THEME = "app_theme"
        private const val KEY_SESSION_COUNT = "session_count"
        private const val KEY_TOTAL_ROUNDS = "total_rounds"
        private const val KEY_LAST_REVIEW_PROMPT_MS = "last_review_prompt_ms"
        private const val KEY_ACHIEVEMENTS = "unlocked_achievements"
        private const val MAX_LEADERBOARD = 10
        private const val NO_VALUE = -1
        private const val REVIEW_COOLDOWN_MS = 14L * 24 * 60 * 60 * 1000
        private const val MIN_SESSIONS_FOR_REVIEW = 3
        private const val MIN_ROUNDS_FOR_REVIEW = 8
        private const val MIN_ROUNDS_SESSION_REVIEW = 5
    }
}
