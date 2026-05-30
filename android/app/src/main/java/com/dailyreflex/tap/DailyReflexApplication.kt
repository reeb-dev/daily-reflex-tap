package com.dailyreflex.tap

import android.app.Application
import android.util.Log
import com.dailyreflex.tap.BuildConfig
import com.dailyreflex.tap.analytics.AnalyticsProvider
import com.dailyreflex.tap.analytics.AppAnalytics
import com.google.android.gms.ads.MobileAds

class DailyReflexApplication : Application() {

    lateinit var analytics: AppAnalytics
        private set

    @Volatile
    var mobileAdsReady: Boolean = false
        private set

    override fun onCreate() {
        super.onCreate()
        analytics = AnalyticsProvider.create(this)
        if (BuildConfig.USE_TEST_ADS) {
            Log.i("MobileAds", "Test ads ON — using Google demo ad unit IDs")
        }
        MobileAds.initialize(this) { status ->
            mobileAdsReady = true
            status.adapterStatusMap.forEach { (name, adapterStatus) ->
                Log.d(
                    "MobileAds",
                    "$name: ${adapterStatus.initializationState} — ${adapterStatus.description}"
                )
            }
        }
    }
}
