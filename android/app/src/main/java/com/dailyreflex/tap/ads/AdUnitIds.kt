package com.dailyreflex.tap.ads

import com.dailyreflex.tap.BuildConfig

/**
 * IDs desde `android/local.properties` (ver ADMOB-IDS-NECESARIOS.md).
 * Sin archivo → IDs de prueba Google.
 */
object AdUnitIds {
    const val BANNER = BuildConfig.ADMOB_BANNER
    const val INTERSTITIAL = BuildConfig.ADMOB_INTERSTITIAL
    const val REWARDED = BuildConfig.ADMOB_REWARDED
}
