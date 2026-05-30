package com.dailyreflex.tap.game

import android.content.res.Resources
import com.dailyreflex.tap.R
import java.util.Locale
import kotlin.random.Random

class RetentionPhrases(private val res: Resources) {

    fun waiting(): String = randomArray(R.array.phrases_waiting)

    fun tooEarly(): String = randomArray(R.array.phrases_too_early)

    fun forResult(reactionMs: Int, isNewBest: Boolean): String {
        if (isNewBest) return newBest(reactionMs)
        val arrayId = when {
            reactionMs < 150 -> R.array.phrases_result_lightning
            reactionMs < 200 -> R.array.phrases_result_fast
            reactionMs < 300 -> R.array.phrases_result_good
            else -> R.array.phrases_result_normal
        }
        return randomArray(arrayId)
    }

    fun newBest(reactionMs: Int): String {
        val template = randomArray(R.array.phrases_new_best)
        return formatIfNeeded(template, reactionMs)
    }

    fun milestone(rounds: Int): String? {
        val arrayId = when (rounds) {
            5 -> R.array.phrases_milestone_5
            10 -> R.array.phrases_milestone_10
            25 -> R.array.phrases_milestone_25
            else -> return null
        }
        return randomArray(arrayId)
    }

    fun ctaAfterResult(bestMs: Int?): String {
        if (bestMs == null) return res.getString(R.string.cta_one_more)
        val template = randomArray(R.array.phrases_cta)
        return formatIfNeeded(template, bestMs)
    }

    fun resolveCelebration(
        reactionMs: Int,
        previousBest: Int?,
        newBestAfterSave: Int?,
        roundsCompleted: Int,
        isNewBest: Boolean
    ): CelebrationType {
        if (isNewBest) return CelebrationType.NewBest
        return when (roundsCompleted) {
            25 -> CelebrationType.Milestone25
            10 -> CelebrationType.Milestone10
            5 -> CelebrationType.Milestone5
            else -> when {
                reactionMs < 150 -> CelebrationType.Lightning
                reactionMs < 200 -> CelebrationType.Fast
                reactionMs < 300 -> CelebrationType.GoodRound
                else -> CelebrationType.None
            }
        }
    }

    fun celebrationEmoji(type: CelebrationType): String? = when (type) {
        CelebrationType.NewBest -> "🏆"
        CelebrationType.Milestone25, CelebrationType.Milestone10 -> "🔥"
        CelebrationType.Milestone5 -> "⭐"
        CelebrationType.Lightning -> "⚡"
        CelebrationType.Fast -> "✨"
        CelebrationType.GoodRound -> "👍"
        CelebrationType.None -> null
    }

    private fun randomArray(arrayId: Int): String {
        val arr = res.getStringArray(arrayId)
        return arr[Random.nextInt(arr.size)]
    }

    private fun formatIfNeeded(template: String, ms: Int): String {
        // Placeholders vienen de strings.xml como %1$d; no usar "%1$d" literal en Kotlin ($d = interpolación).
        return if (template.contains("%1")) {
            String.format(Locale.getDefault(), template, ms)
        } else {
            template
        }
    }
}
