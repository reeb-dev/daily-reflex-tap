package com.dailyreflex.tap.ads

import android.app.Activity
import android.util.Log
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform

/**
 * UMP — consentimiento UE/UK. Siempre llama [onReady] al terminar (éxito o error)
 * para que AdMob pueda cargar anuncios.
 */
object ConsentHelper {

    private const val TAG = "ConsentHelper"

    fun requestIfNeeded(activity: Activity, onReady: () -> Unit) {
        val consentInfo = UserMessagingPlatform.getConsentInformation(activity)
        val params = ConsentRequestParameters.Builder().build()

        consentInfo.requestConsentInfoUpdate(
            activity,
            params,
            {
                UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { formError ->
                    if (formError != null) {
                        Log.w(TAG, "Consent form error: ${formError.message}")
                    }
                    Log.d(TAG, "Consent done, canRequestAds=${consentInfo.canRequestAds()}")
                    onReady()
                }
            },
            { formError ->
                Log.w(TAG, "Consent info update failed: ${formError.message} — loading ads anyway")
                onReady()
            }
        )
    }
}
