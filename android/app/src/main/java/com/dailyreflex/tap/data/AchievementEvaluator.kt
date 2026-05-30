package com.dailyreflex.tap.data

data class AchievementRoundContext(
    val reactionMs: Int,
    val isNewBest: Boolean,
    val roundsThisSession: Int,
    val totalRoundsPlayed: Int,
    val streakDays: Int,
    val dailyChallengeBeat: Boolean
)

object AchievementEvaluator {

    fun evaluateAndUnlock(
        repo: ScoreRepository,
        ctx: AchievementRoundContext
    ): List<AchievementId> {
        val best = repo.getBestReactionMs()
        val leaderboardSize = repo.getLocalLeaderboard().size
        val newly = mutableListOf<AchievementId>()

        for (id in AchievementId.all) {
            if (repo.isAchievementUnlocked(id.storageKey)) continue
            if (!isMet(id, ctx, best, leaderboardSize)) continue
            if (repo.unlockAchievement(id.storageKey)) {
                newly.add(id)
            }
        }
        return newly
    }

    private fun isMet(
        id: AchievementId,
        ctx: AchievementRoundContext,
        bestMs: Int?,
        leaderboardSize: Int
    ): Boolean = when (id) {
        AchievementId.FIRST_ROUND -> ctx.totalRoundsPlayed >= 1
        AchievementId.FAST_300 -> (bestMs != null && bestMs <= 300) || ctx.reactionMs <= 300
        AchievementId.FAST_200 -> (bestMs != null && bestMs <= 200) || ctx.reactionMs <= 200
        AchievementId.LIGHTNING_150 -> (bestMs != null && bestMs <= 150) || ctx.reactionMs <= 150
        AchievementId.NEW_BEST -> ctx.isNewBest
        AchievementId.STREAK_3 -> ctx.streakDays >= 3
        AchievementId.STREAK_7 -> ctx.streakDays >= 7
        AchievementId.ROUNDS_10 -> ctx.totalRoundsPlayed >= 10
        AchievementId.ROUNDS_50 -> ctx.totalRoundsPlayed >= 50
        AchievementId.SESSION_5 -> ctx.roundsThisSession >= 5
        AchievementId.DAILY_CHALLENGE -> ctx.dailyChallengeBeat
        AchievementId.TOP_SCORES_5 -> leaderboardSize >= 5
    }
}
