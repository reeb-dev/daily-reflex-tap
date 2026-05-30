package com.dailyreflex.tap.ui

import androidx.compose.ui.graphics.Color
import com.dailyreflex.tap.data.AppThemeKind

data class GameThemeColors(
    val wait: Color,
    val signal: Color,
    val tooEarly: Color,
    val resultBg: Color
)

/** Paleta suavizada — verde TAP menos agresivo para ojos en sesiones cortas. */
fun colorsForTheme(theme: AppThemeKind): GameThemeColors = when (theme) {
    AppThemeKind.CLASSIC -> GameThemeColors(
        wait = Color(0xFFB85C5C),
        signal = Color(0xFF6B9E7A),
        tooEarly = Color(0xFFD4895C),
        resultBg = Color(0xFF1A1F1C)
    )
    AppThemeKind.NEON -> GameThemeColors(
        wait = Color(0xFF7E57A6),
        signal = Color(0xFF5CBFA8),
        tooEarly = Color(0xFFE09060),
        resultBg = Color(0xFF141820)
    )
    AppThemeKind.MIDNIGHT -> GameThemeColors(
        wait = Color(0xFF546E7A),
        signal = Color(0xFF5A9E8F),
        tooEarly = Color(0xFFB87A5A),
        resultBg = Color(0xFF0D1110)
    )
}
