package com.dailyreflex.tap

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dailyreflex.tap.ads.AdsManager
import com.dailyreflex.tap.ads.ConsentHelper
import com.dailyreflex.tap.data.ScoreRepository
import com.dailyreflex.tap.feedback.SoundFeedback
import com.dailyreflex.tap.game.ReflexViewModel
import com.dailyreflex.tap.review.ReviewPromptManager
import com.dailyreflex.tap.ui.AppNavigation
import com.dailyreflex.tap.ui.BrandedSplashScreen
import com.dailyreflex.tap.ui.GameAdsCallbacks
import com.dailyreflex.tap.ui.theme.DailyReflexTapTheme

class MainActivity : ComponentActivity() {

    private var keepSystemSplash = true

    private lateinit var adsManager: AdsManager
    private lateinit var soundFeedback: SoundFeedback
    private lateinit var reviewPromptManager: ReviewPromptManager

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition { keepSystemSplash }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        adsManager = AdsManager(this)
        soundFeedback = SoundFeedback()
        reviewPromptManager = ReviewPromptManager(this, ScoreRepository(this))
        val analytics = (application as DailyReflexApplication).analytics

        fun startLoadingAds() {
            Log.d("MainActivity", "Starting ad loads…")
            adsManager.loadAll()
        }

        ConsentHelper.requestIfNeeded(this) { startLoadingAds() }

        setContent {
            val viewModel: ReflexViewModel = viewModel()
            val rewardedReady by adsManager.rewardedReady.collectAsStateWithLifecycle(
                initialValue = adsManager.canShowRewarded()
            )
            val adsCallbacks = remember(rewardedReady) {
                GameAdsCallbacks(
                    canShowRewarded = rewardedReady,
                    onPlayAgain = { rounds, continuePlay ->
                        adsManager.maybeShowInterstitial(rounds) { continuePlay() }
                    },
                    onShowRewarded = { onReward ->
                        adsManager.showRewarded(
                            onReward = onReward,
                            onRewardedForAnalytics = {
                                analytics.logAdRewarded("game_result")
                            }
                        )
                    }
                )
            }
            DailyReflexTapTheme(darkTheme = true) {
                var showBrandedSplash by remember { mutableStateOf(true) }
                if (showBrandedSplash) {
                    BrandedSplashScreen(
                        onFinished = {
                            showBrandedSplash = false
                            keepSystemSplash = false
                        }
                    )
                } else {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AppNavigation(
                            viewModel = viewModel,
                            adsManager = adsManager,
                            adsCallbacks = adsCallbacks,
                            soundFeedback = soundFeedback,
                            reviewPromptManager = reviewPromptManager,
                            onSessionStart = { adsManager.resetSessionCounts() }
                        )
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        if (::soundFeedback.isInitialized) {
            soundFeedback.release()
        }
        super.onDestroy()
    }
}
