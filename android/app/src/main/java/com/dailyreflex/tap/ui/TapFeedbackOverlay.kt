package com.dailyreflex.tap.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import com.dailyreflex.tap.game.ReflexPhase

@Composable
fun TapFeedbackOverlay(
    phase: ReflexPhase,
    successBurstToken: Int,
    tooEarlyBurstToken: Int,
    ringColor: Color,
    modifier: Modifier = Modifier
) {
    val burstProgress = remember { Animatable(0f) }
    val earlyBurstProgress = remember { Animatable(0f) }

    LaunchedEffect(successBurstToken) {
        if (successBurstToken <= 0) return@LaunchedEffect
        burstProgress.snapTo(0f)
        burstProgress.animateTo(1f, tween(700, easing = FastOutSlowInEasing))
    }

    LaunchedEffect(tooEarlyBurstToken) {
        if (tooEarlyBurstToken <= 0) return@LaunchedEffect
        earlyBurstProgress.snapTo(0f)
        earlyBurstProgress.animateTo(1f, tween(500, easing = FastOutSlowInEasing))
    }

    val showSignalWaves = phase == ReflexPhase.Signal
    val showWaitWaves = phase == ReflexPhase.Waiting
    val infinite = rememberInfiniteTransition(label = "tap_waves")
    val wave1 by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1400, easing = LinearEasing), RepeatMode.Restart),
        label = "w1"
    )
    val wave2 by infinite.animateFloat(
        initialValue = 0.33f,
        targetValue = 1.33f,
        animationSpec = infiniteRepeatable(tween(1400, easing = LinearEasing), RepeatMode.Restart),
        label = "w2"
    )
    val waitPulse by infinite.animateFloat(
        initialValue = 0.2f,
        targetValue = 0.55f,
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing), RepeatMode.Restart),
        label = "wait_pulse"
    )

    Box(modifier = modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val maxR = size.minDimension * 0.55f
            val stroke = Stroke(width = size.minDimension * 0.012f)

            if (showWaitWaves) {
                val r = maxR * waitPulse * 0.85f
                drawCircle(
                    color = Color.White.copy(alpha = 0.12f),
                    radius = r,
                    center = center,
                    style = stroke
                )
            }
            if (showSignalWaves) {
                listOf(wave1, wave2, (wave1 + 0.66f) % 1f, (wave2 + 0.5f) % 1f).forEach { t ->
                    val r = maxR * (t % 1f)
                    val alpha = (1f - (t % 1f)) * 0.42f
                    drawCircle(
                        color = Color.White.copy(alpha = alpha),
                        radius = r,
                        center = center,
                        style = stroke
                    )
                }
            }

            val burstR = maxR * burstProgress.value
            if (burstProgress.value > 0f) {
                listOf(0.35f, 0.65f, 1f).forEach { scale ->
                    val r = burstR * scale
                    val alpha = (1f - burstProgress.value * scale).coerceIn(0f, 1f) * 0.5f
                    drawCircle(
                        color = ringColor.copy(alpha = alpha),
                        radius = r,
                        center = center,
                        style = stroke
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = alpha * 0.6f),
                        radius = r * 0.92f,
                        center = center,
                        style = stroke
                    )
                }
            }

            val earlyR = maxR * 0.7f * earlyBurstProgress.value
            if (earlyBurstProgress.value > 0f) {
                drawCircle(
                    color = Color.White.copy(alpha = (1f - earlyBurstProgress.value) * 0.4f),
                    radius = earlyR,
                    center = center,
                    style = stroke
                )
            }
        }
    }
}
