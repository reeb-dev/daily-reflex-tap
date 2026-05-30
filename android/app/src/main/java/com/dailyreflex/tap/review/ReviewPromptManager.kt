package com.dailyreflex.tap.review

import android.app.Activity
import com.google.android.play.core.review.ReviewManagerFactory
import com.dailyreflex.tap.data.ScoreRepository

class ReviewPromptManager(
    private val activity: Activity,
    private val scoreRepo: ScoreRepository
) {

    fun maybeShow(roundsThisSession: Int) {
        if (!scoreRepo.shouldShowReviewPrompt(roundsThisSession)) return
        val manager = ReviewManagerFactory.create(activity)
        manager.requestReviewFlow().addOnCompleteListener { task ->
            if (!task.isSuccessful) return@addOnCompleteListener
            val info = task.result
            manager.launchReviewFlow(activity, info).addOnCompleteListener {
                scoreRepo.markReviewPromptShown()
            }
        }
    }
}
