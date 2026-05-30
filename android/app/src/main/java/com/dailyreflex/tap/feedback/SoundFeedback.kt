package com.dailyreflex.tap.feedback

import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper
import android.view.View

/**
 * Tonos cortos y suaves (volumen bajo). Sin archivos de audio extra.
 */
class SoundFeedback {

    private val tone = ToneGenerator(AudioManager.STREAM_MUSIC, VOLUME)
    private val handler = Handler(Looper.getMainLooper())
    private var released = false

    /** Pantalla verde — momento de reaccionar. */
    fun playGreenReady() {
        tone.startTone(ToneGenerator.TONE_PROP_BEEP, 45)
    }

    /** Resultado normal (ms mostrado). */
    fun playResult() {
        tone.startTone(ToneGenerator.TONE_PROP_ACK, 55)
    }

    /** Tap antes de tiempo — discreto, no alarmante. */
    fun playTooEarly(@Suppress("UNUSED_PARAMETER") view: View? = null) {
        tone.startTone(ToneGenerator.TONE_PROP_BEEP2, 65)
    }

    /** Nuevo récord — dos pings muy cortos. */
    fun playNewBest(@Suppress("UNUSED_PARAMETER") view: View? = null) {
        tone.startTone(ToneGenerator.TONE_PROP_ACK, 50)
        handler.postDelayed({
            if (released) return@postDelayed
            tone.startTone(ToneGenerator.TONE_DTMF_1, 55)
        }, 85)
    }

    /** Logro desbloqueado — tres tonos suaves ascendentes. */
    fun playAchievementUnlock() {
        tone.startTone(ToneGenerator.TONE_DTMF_1, 40)
        handler.postDelayed({
            if (released) return@postDelayed
            tone.startTone(ToneGenerator.TONE_DTMF_3, 45)
        }, 70)
        handler.postDelayed({
            if (released) return@postDelayed
            tone.startTone(ToneGenerator.TONE_PROP_ACK, 55)
        }, 150)
    }

    @Suppress("UNUSED_PARAMETER")
    fun playTapSuccess(view: View?) = playGreenReady()

    fun release() {
        released = true
        handler.removeCallbacksAndMessages(null)
        tone.release()
    }

    companion object {
        /** 0–100; ~36 = discreto en el altavoz del móvil */
        private const val VOLUME = 36
    }
}
