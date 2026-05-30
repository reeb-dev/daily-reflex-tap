package com.dailyreflex.tap.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.dailyreflex.tap.BuildConfig
import com.dailyreflex.tap.R
import com.dailyreflex.tap.data.AchievementId
import com.dailyreflex.tap.data.AppThemeKind
import com.dailyreflex.tap.game.MenuMotivationInput
import com.dailyreflex.tap.game.PlayMotivation

@Composable
fun MenuScreen(
    bestReactionMs: Int?,
    streakDays: Int,
    dailyChallengeTargetMs: Int,
    dailyBestMs: Int?,
    localLeaderboard: List<Int>,
    totalRoundsPlayed: Int,
    unlockedAchievementKeys: Set<String>,
    appTheme: AppThemeKind,
    onThemeSelected: (AppThemeKind) -> Unit,
    onOpenRecords: () -> Unit,
    onStart: () -> Unit,
    modifier: Modifier = Modifier
) {
    val themeColors = colorsForTheme(appTheme)
    val resources = LocalContext.current.resources
    val motivation = remember(resources) { PlayMotivation(resources) }
    val menuInput = MenuMotivationInput(
        bestReactionMs = bestReactionMs,
        streakDays = streakDays,
        dailyTargetMs = dailyChallengeTargetMs,
        dailyBestMs = dailyBestMs,
        totalRoundsPlayed = totalRoundsPlayed,
        unlockedKeys = unlockedAchievementKeys
    )
    val menuMotivation = motivation.menuLine(menuInput)
    val startHint = motivation.startButtonHint(menuInput)
    val unlockedCount = AchievementId.all.count { it.storageKey in unlockedAchievementKeys }
    val signalGreen = Color(0xFF6B9E7A)

    val scrollState = rememberScrollState()
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(themeColors.resultBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = maxHeight)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .widthIn(max = 400.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = stringResource(R.string.menu_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = Color.White.copy(alpha = 0.78f),
            modifier = Modifier.fillMaxWidth()
        )

        if (BuildConfig.USE_TEST_ADS) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Test ads ON",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        MotivationLine(message = menuMotivation)

        Spacer(modifier = Modifier.height(14.dp))
        MenuScoreSummary(
            bestReactionMs = bestReactionMs,
            streakDays = streakDays,
            dailyChallengeTargetMs = dailyChallengeTargetMs,
            dailyBestMs = dailyBestMs,
            topScores = localLeaderboard,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = onStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = signalGreen)
        ) {
            Text(
                text = stringResource(R.string.start),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = startHint,
            style = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center,
            color = Color.White.copy(alpha = 0.65f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedButton(
            onClick = onOpenRecords,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(stringResource(R.string.menu_records))
                Text(
                    text = stringResource(R.string.achievements_progress, unlockedCount, AchievementId.all.size),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFFFD54F).copy(alpha = 0.85f)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        MenuThemeSection(
            themeColors = themeColors,
            appTheme = appTheme,
            onThemeSelected = onThemeSelected
        )
        Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun MenuThemeSection(
    themeColors: GameThemeColors,
    appTheme: AppThemeKind,
    onThemeSelected: (AppThemeKind) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.theme_label),
            style = MaterialTheme.typography.labelMedium,
            color = Color.White.copy(alpha = 0.55f),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ThemeColorSwatch(themeColors.wait, Modifier.weight(1f))
            ThemeColorSwatch(themeColors.signal, Modifier.weight(1f))
            ThemeColorSwatch(themeColors.tooEarly, Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally)
        ) {
            ThemeChip(AppThemeKind.CLASSIC, R.string.theme_classic, appTheme, onThemeSelected)
            ThemeChip(AppThemeKind.NEON, R.string.theme_neon, appTheme, onThemeSelected)
            ThemeChip(AppThemeKind.MIDNIGHT, R.string.theme_midnight, appTheme, onThemeSelected)
        }
    }
}

@Composable
private fun ThemeColorSwatch(color: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(6.dp)
            .clip(RoundedCornerShape(3.dp))
            .background(color)
    )
}

@Composable
private fun ThemeChip(
    kind: AppThemeKind,
    labelRes: Int,
    selected: AppThemeKind,
    onSelect: (AppThemeKind) -> Unit
) {
    FilterChip(
        selected = selected == kind,
        onClick = { onSelect(kind) },
        label = { Text(stringResource(labelRes), style = MaterialTheme.typography.labelSmall) }
    )
}
