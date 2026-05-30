package com.dailyreflex.tap.ads

import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifica que los IDs de prueba oficiales de Google tienen el formato AdMob esperado.
 */
class AdMobGoogleTestIdsTest {

    @Test
    fun testAppId_usesGoogleSamplePublisher() {
        assertTrue(AdMobGoogleTestIds.APP_ID.startsWith("ca-app-pub-3940256099942544~"))
    }

    @Test
    fun testBanner_isOfficialTestUnit() {
        assertTrue(AdMobGoogleTestIds.BANNER.contains("3940256099942544/6300978111"))
    }

    @Test
    fun testInterstitial_isOfficialTestUnit() {
        assertTrue(AdMobGoogleTestIds.INTERSTITIAL.contains("3940256099942544/1033173712"))
    }

    @Test
    fun testRewarded_isOfficialTestUnit() {
        assertTrue(AdMobGoogleTestIds.REWARDED.contains("3940256099942544/5224354917"))
    }
}
