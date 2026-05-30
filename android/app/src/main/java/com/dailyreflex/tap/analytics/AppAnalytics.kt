package com.dailyreflex.tap.analytics

import android.content.Context
import android.os.Bundle
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.analytics.FirebaseAnalytics

interface AppAnalytics {
    fun logRoundComplete(reactionMs: Int)
    fun logAdRewarded(placement: String)
}

private class LogAnalytics : AppAnalytics {
    override fun logRoundComplete(reactionMs: Int) {
        Log.d(TAG, "round_complete ms=$reactionMs")
    }

    override fun logAdRewarded(placement: String) {
        Log.d(TAG, "ad_rewarded placement=$placement")
    }

    companion object {
        private const val TAG = "AppAnalytics"
    }
}

private class FirebaseAnalyticsImpl(
    private val firebase: FirebaseAnalytics
) : AppAnalytics {
    override fun logRoundComplete(reactionMs: Int) {
        firebase.logEvent(
            "round_complete",
            Bundle().apply { putInt("reaction_ms", reactionMs) }
        )
    }

    override fun logAdRewarded(placement: String) {
        firebase.logEvent(
            "ad_rewarded",
            Bundle().apply { putString("placement", placement) }
        )
    }
}

object AnalyticsProvider {
    fun create(context: Context): AppAnalytics {
        return try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                FirebaseApp.initializeApp(context)
            }
            FirebaseAnalyticsImpl(FirebaseAnalytics.getInstance(context))
        } catch (e: Exception) {
            Log.w("AppAnalytics", "Firebase unavailable, using log only: ${e.message}")
            LogAnalytics()
        }
    }
}
