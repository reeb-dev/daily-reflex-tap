package com.dailyreflex.tap.data

import com.dailyreflex.tap.R

enum class AchievementId(
    val storageKey: String,
    val titleRes: Int,
    val descriptionRes: Int
) {
    FIRST_ROUND(
        "first_round",
        R.string.ach_first_round_title,
        R.string.ach_first_round_desc
    ),
    FAST_300(
        "fast_300",
        R.string.ach_fast_300_title,
        R.string.ach_fast_300_desc
    ),
    FAST_200(
        "fast_200",
        R.string.ach_fast_200_title,
        R.string.ach_fast_200_desc
    ),
    LIGHTNING_150(
        "lightning_150",
        R.string.ach_lightning_150_title,
        R.string.ach_lightning_150_desc
    ),
    NEW_BEST(
        "new_best",
        R.string.ach_new_best_title,
        R.string.ach_new_best_desc
    ),
    STREAK_3(
        "streak_3",
        R.string.ach_streak_3_title,
        R.string.ach_streak_3_desc
    ),
    STREAK_7(
        "streak_7",
        R.string.ach_streak_7_title,
        R.string.ach_streak_7_desc
    ),
    ROUNDS_10(
        "rounds_10",
        R.string.ach_rounds_10_title,
        R.string.ach_rounds_10_desc
    ),
    ROUNDS_50(
        "rounds_50",
        R.string.ach_rounds_50_title,
        R.string.ach_rounds_50_desc
    ),
    SESSION_5(
        "session_5",
        R.string.ach_session_5_title,
        R.string.ach_session_5_desc
    ),
    DAILY_CHALLENGE(
        "daily_challenge",
        R.string.ach_daily_title,
        R.string.ach_daily_desc
    ),
    TOP_SCORES_5(
        "top_scores_5",
        R.string.ach_top5_title,
        R.string.ach_top5_desc
    );

    companion object {
        val all: List<AchievementId> = entries

        fun fromKey(key: String): AchievementId? = entries.find { it.storageKey == key }
    }
}
