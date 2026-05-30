package com.dailyreflex.tap.ads

import android.app.Activity
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.dailyreflex.tap.BuildConfig
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AdsManager(private val activity: Activity) {

    private val handler = Handler(Looper.getMainLooper())
    private var interstitial: InterstitialAd? = null
    private var rewarded: RewardedAd? = null
    private var lastInterstitialAtMs = 0L
    private var rewardedCountThisSession = 0
    private var interstitialLoadAttempts = 0
    private var rewardedLoadAttempts = 0

    private var pendingInterstitial = false
    private var pendingOnDone: (() -> Unit)? = null
    private var pendingTimeoutRunnable: Runnable? = null

    private val _rewardedReady = MutableStateFlow(false)
    val rewardedReady: StateFlow<Boolean> = _rewardedReady.asStateFlow()

    private val _interstitialReady = MutableStateFlow(false)
    val interstitialReady: StateFlow<Boolean> = _interstitialReady.asStateFlow()

    init {
        if (BuildConfig.USE_TEST_ADS) {
            Log.i(TAG, ">>> MODO TEST ADS (Google demo) — debes ver anuncios al Run debug <<<")
        }
        Log.d(
            TAG,
            "Units: banner=${AdUnitIds.BANNER} interstitial=${AdUnitIds.INTERSTITIAL} rewarded=${AdUnitIds.REWARDED}"
        )
    }

    fun loadInterstitial() {
        InterstitialAd.load(
            activity,
            AdUnitIds.INTERSTITIAL,
            AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitial = ad
                    interstitialLoadAttempts = 0
                    _interstitialReady.value = true
                    Log.i(TAG, "Interstitial loaded")
                    if (pendingInterstitial) {
                        tryShowPendingInterstitial()
                    }
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    interstitial = null
                    _interstitialReady.value = false
                    Log.w(TAG, "Interstitial load failed [${error.code}]: ${error.message}")
                    interstitialLoadAttempts++
                    if (interstitialLoadAttempts < MAX_LOAD_RETRIES) {
                        handler.postDelayed({ loadInterstitial() }, RETRY_DELAY_MS)
                    } else if (pendingInterstitial) {
                        finishPendingWithoutAd()
                    }
                }
            }
        )
    }

    fun loadRewarded() {
        RewardedAd.load(
            activity,
            AdUnitIds.REWARDED,
            AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    rewarded = ad
                    rewardedLoadAttempts = 0
                    _rewardedReady.value = true
                    Log.i(TAG, "Rewarded loaded")
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    rewarded = null
                    _rewardedReady.value = false
                    Log.w(TAG, "Rewarded load failed [${error.code}]: ${error.message}")
                    rewardedLoadAttempts++
                    if (rewardedLoadAttempts < MAX_LOAD_RETRIES) {
                        handler.postDelayed({ loadRewarded() }, RETRY_DELAY_MS)
                    }
                }
            }
        )
    }

    fun loadAll() {
        Log.d(TAG, "loadAll()")
        loadInterstitial()
        loadRewarded()
    }

    fun resetSessionCounts() {
        rewardedCountThisSession = 0
    }

    fun canShowRewarded(): Boolean =
        rewarded != null && rewardedCountThisSession < MAX_REWARDED_PER_SESSION

    fun showRewarded(
        onReward: () -> Unit,
        onDismiss: () -> Unit = {},
        onRewardedForAnalytics: (() -> Unit)? = null
    ) {
        val ad = rewarded
        if (ad == null || rewardedCountThisSession >= MAX_REWARDED_PER_SESSION) {
            Log.w(TAG, "Rewarded not available (loaded=${rewarded != null}, count=$rewardedCountThisSession)")
            loadRewarded()
            onDismiss()
            return
        }
        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                rewarded = null
                _rewardedReady.value = false
                loadRewarded()
                onDismiss()
            }

            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                Log.w(TAG, "Rewarded show failed: ${error.message}")
                rewarded = null
                _rewardedReady.value = false
                loadRewarded()
                onDismiss()
            }
        }
        ad.show(activity) {
            rewardedCountThisSession++
            onRewardedForAnalytics?.invoke()
            onReward()
        }
    }

    /**
     * Interstitial al pulsar Play again en rondas 3, 6, 9…
     * Si aún no cargó, espera hasta 5 s o sigue el juego.
     */
    fun maybeShowInterstitial(roundsCompleted: Int, onDone: () -> Unit) {
        if (!shouldShowInterstitialNow(roundsCompleted)) {
            onDone()
            return
        }
        val now = System.currentTimeMillis()
        if (now - lastInterstitialAtMs < INTERSTITIAL_COOLDOWN_MS) {
            Log.d(TAG, "Interstitial cooldown (${(now - lastInterstitialAtMs) / 1000}s)")
            onDone()
            return
        }
        val ad = interstitial
        if (ad == null) {
            Log.i(TAG, "Interstitial not ready at round $roundsCompleted — waiting…")
            pendingInterstitial = true
            pendingOnDone = onDone
            loadInterstitial()
            schedulePendingTimeout()
            return
        }
        showInterstitialInternal(ad, onDone)
    }

    private fun shouldShowInterstitialNow(roundsCompleted: Int): Boolean =
        roundsCompleted >= 3 && roundsCompleted % 3 == 0

    private fun tryShowPendingInterstitial() {
        val onDone = pendingOnDone ?: return
        val ad = interstitial
        if (ad == null) return
        cancelPendingTimeout()
        pendingInterstitial = false
        pendingOnDone = null
        showInterstitialInternal(ad, onDone)
    }

    private fun finishPendingWithoutAd() {
        cancelPendingTimeout()
        pendingInterstitial = false
        pendingOnDone?.invoke()
        pendingOnDone = null
    }

    private fun schedulePendingTimeout() {
        cancelPendingTimeout()
        pendingTimeoutRunnable = Runnable {
            if (pendingInterstitial) {
                Log.w(TAG, "Interstitial wait timeout — continuing without ad")
                finishPendingWithoutAd()
            }
        }
        handler.postDelayed(pendingTimeoutRunnable!!, PENDING_INTERSTITIAL_MS)
    }

    private fun cancelPendingTimeout() {
        pendingTimeoutRunnable?.let { handler.removeCallbacks(it) }
        pendingTimeoutRunnable = null
    }

    private fun showInterstitialInternal(ad: InterstitialAd, onDone: () -> Unit) {
        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                interstitial = null
                _interstitialReady.value = false
                lastInterstitialAtMs = System.currentTimeMillis()
                loadInterstitial()
                onDone()
            }

            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                Log.w(TAG, "Interstitial show failed: ${error.message}")
                interstitial = null
                _interstitialReady.value = false
                loadInterstitial()
                onDone()
            }

            override fun onAdShowedFullScreenContent() {
                Log.i(TAG, "Interstitial showed")
            }
        }
        ad.show(activity)
    }

    companion object {
        private const val TAG = "AdsManager"
        private const val MAX_REWARDED_PER_SESSION = 3
        /** Entre interstitials (antes 90s — demasiado para 9 rondas rápidas). */
        private const val INTERSTITIAL_COOLDOWN_MS = 30_000L
        private const val MAX_LOAD_RETRIES = 5
        private const val RETRY_DELAY_MS = 4_000L
        private const val PENDING_INTERSTITIAL_MS = 5_000L
    }
}
