package com.dailyreflex.tap.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dailyreflex.tap.R
import com.dailyreflex.tap.data.AchievementId
import com.dailyreflex.tap.data.AppThemeKind
import com.dailyreflex.tap.game.MenuMotivationInput
import com.dailyreflex.tap.game.PlayMotivation

@Composable
fun RecordsScreen(
    bestReactionMs: Int?,
    streakDays: Int,
    dailyChallengeTargetMs: Int,
    dailyBestMs: Int?,
    totalRoundsPlayed: Int,
    localLeaderboard: List<Int>,
    unlockedAchievementKeys: Set<String>,
    appTheme: AppThemeKind,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val themeColors = colorsForTheme(appTheme)
    val unlockedCount = AchievementId.all.count { it.storageKey in unlockedAchievementKeys }
    val totalAchievements = AchievementId.all.size
    val resources = LocalContext.current.resources
    val playMotivation = remember(resources) { PlayMotivation(resources) }
    val recordsNudge = playMotivation.menuLine(
        MenuMotivationInput(
            bestReactionMs = bestReactionMs,
            streakDays = streakDays,
            dailyTargetMs = dailyChallengeTargetMs,
            dailyBestMs = dailyBestMs,
            totalRoundsPlayed = totalRoundsPlayed,
            unlockedKeys = unlockedAchievementKeys
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(themeColors.resultBg)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = stringResource(R.string.records_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.records_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.85f)
        )
        Spacer(modifier = Modifier.height(12.dp))
        MotivationLine(message = recordsNudge)
        Spacer(modifier = Modifier.height(16.dp))

        StatsCard(
            bestReactionMs = bestReactionMs,
            streakDays = streakDays,
            dailyChallengeTargetMs = dailyChallengeTargetMs,
            dailyBestMs = dailyBestMs,
            totalRoundsPlayed = totalRoundsPlayed,
            unlockedCount = unlockedCount,
            totalAchievements = totalAchievements
        )

        if (localLeaderboard.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle(stringResource(R.string.leaderboard_title))
            Spacer(modifier = Modifier.height(8.dp))
            localLeaderboard.forEachIndexed { index, ms ->
                Text(
                    text = stringResource(R.string.leaderboard_rank, index + 1, ms),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        SectionTitle(stringResource(R.string.achievements_section))
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.achievements_progress, unlockedCount, totalAchievements),
            style = MaterialTheme.typography.labelLarge,
            color = Color(0xFFFFD54F)
        )
        Spacer(modifier = Modifier.height(12.dp))

        AchievementId.all.forEach { achievement ->
            val unlocked = achievement.storageKey in unlockedAchievementKeys
            AchievementCard(
                title = stringResource(achievement.titleRes),
                description = stringResource(achievement.descriptionRes),
                unlocked = unlocked
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.records_back))
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = Color.White
    )
}

@Composable
private fun StatsCard(
    bestReactionMs: Int?,
    streakDays: Int,
    dailyChallengeTargetMs: Int,
    dailyBestMs: Int?,
    totalRoundsPlayed: Int,
    unlockedCount: Int,
    totalAchievements: Int
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.12f)),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            StatRow(
                label = stringResource(R.string.records_best),
                value = bestReactionMs?.let { stringResource(R.string.game_ms, it) }
                    ?: stringResource(R.string.menu_no_record)
            )
            if (streakDays > 0) {
                StatRow(
                    label = stringResource(R.string.records_streak),
                    value = stringResource(R.string.streak_days, streakDays)
                )
            }
            StatRow(
                label = stringResource(R.string.records_rounds_total),
                value = totalRoundsPlayed.toString()
            )
            StatRow(
                label = stringResource(R.string.daily_challenge, dailyChallengeTargetMs),
                value = dailyBestMs?.let { stringResource(R.string.daily_best, it) }
                    ?: "—"
            )
            StatRow(
                label = stringResource(R.string.records_trophies),
                value = stringResource(R.string.achievements_progress, unlockedCount, totalAchievements)
            )
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = Color.White.copy(alpha = 0.75f), style = MaterialTheme.typography.bodySmall)
        Text(text = value, color = Color.White, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun AchievementCard(
    title: String,
    description: String,
    unlocked: Boolean
) {
    val accent = if (unlocked) Color(0xFFFFD54F) else Color.White.copy(alpha = 0.35f)
    val bg = if (unlocked) Color(0xFFFFD54F).copy(alpha = 0.15f) else Color.White.copy(alpha = 0.06f)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = if (unlocked) Color.White else Color.White.copy(alpha = 0.55f)
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = if (unlocked) 0.8f else 0.45f)
            )
        }
        Text(
            text = if (unlocked) stringResource(R.string.achievement_unlocked) else stringResource(R.string.achievement_locked),
            style = MaterialTheme.typography.labelSmall,
            color = accent,
            fontWeight = FontWeight.Bold
        )
    }
}
