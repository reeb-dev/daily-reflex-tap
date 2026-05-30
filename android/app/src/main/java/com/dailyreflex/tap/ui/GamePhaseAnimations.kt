package com.dailyreflex.tap.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dailyreflex.tap.game.CelebrationType
import com.dailyreflex.tap.game.ReflexPhase
import com.dailyreflex.tap.game.ReflexUiState

@Composable
fun rememberAnimatedGameBackground(
    phase: ReflexPhase,
    themeColors: GameThemeColors
): Color {
    val target = when (phase) {
        ReflexPhase.Waiting -> themeColors.wait
        ReflexPhase.Signal -> themeColors.signal
        ReflexPhase.TooEarly -> themeColors.tooEarly
        ReflexPhase.Result -> themeColors.resultBg
    }
    return animateColorAsState(
        targetValue = target,
        animationSpec = tween(durationMillis = 380, easing = FastOutSlowInEasing),
        label = "game_bg"
    ).value
}

@Composable
fun AnimatedGameCenterContent(
    state: ReflexUiState,
    roundLabelText: String,
    modifier: Modifier = Modifier
) {
    val shakeX = remember { Animatable(0f) }
    val popScale = remember { Animatable(1f) }

    LaunchedEffect(state.phase) {
        when (state.phase) {
            ReflexPhase.TooEarly -> {
                shakeX.snapTo(0f)
                repeat(4) {
                    shakeX.animateTo(14f, tween(45))
                    shakeX.animateTo(-14f, tween(45))
                }
                shakeX.animateTo(0f, tween(60))
            }
            ReflexPhase.Result -> {
                popScale.snapTo(0.72f)
                popScale.animateTo(
                    1f,
                    spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
                )
            }
            ReflexPhase.Signal -> {
                popScale.snapTo(0.92f)
                popScale.animateTo(1f, tween(220, easing = FastOutSlowInEasing))
            }
            else -> popScale.snapTo(1f)
        }
    }

    val infinite = rememberInfiniteTransition(label = "game_pulse")
    val tapPulse by infinite.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(420, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "tap_pulse"
    )
    val waitBreath by infinite.animateFloat(
        initialValue = 0.88f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wait_breath"
    )

    val contentScale = when (state.phase) {
        ReflexPhase.Signal -> tapPulse * popScale.value
        ReflexPhase.Waiting -> waitBreath
        else -> popScale.value
    }

    Column(
        modifier = modifier
            .offset(x = shakeX.value.dp)
            .graphicsLayer {
                scaleX = contentScale
                scaleY = contentScale
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = roundLabelText,
            color = Color.White.copy(alpha = 0.85f),
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        val statusColor = when {
            state.celebration == CelebrationType.NewBest -> Color(0xFFFFD54F)
            state.phase == ReflexPhase.Signal -> Color.White
            state.phase == ReflexPhase.TooEarly -> Color(0xFFFFE0B2)
            else -> Color.White
        }
        Text(
            text = state.statusMessage,
            color = statusColor,
            fontSize = when (state.phase) {
                ReflexPhase.Result -> 48.sp
                ReflexPhase.Signal -> 36.sp
                else -> 32.sp
            },
            fontWeight = FontWeight.Bold
        )
        AnimatedVisibility(
            visible = state.hookPhrase != null,
            enter = fadeIn(tween(280)) + slideInVertically { it / 3 },
            exit = fadeOut(tween(180))
        ) {
            state.hookPhrase?.let { hook ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = hook,
                        color = Color.White.copy(alpha = 0.92f),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun AnimatedGameBottomPanel(
    visible: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = slideInVertically(initialOffsetY = { it / 2 }) + fadeIn(tween(320)),
        exit = slideOutVertically(targetOffsetY = { it / 3 }) + fadeOut(tween(200))
    ) {
        content()
    }
}
