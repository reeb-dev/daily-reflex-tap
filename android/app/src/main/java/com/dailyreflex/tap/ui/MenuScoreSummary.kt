package com.dailyreflex.tap.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dailyreflex.tap.R

@Composable
fun MenuScoreSummary(
    bestReactionMs: Int?,
    streakDays: Int,
    dailyChallengeTargetMs: Int,
    dailyBestMs: Int?,
    topScores: List<Int>,
    modifier: Modifier = Modifier
) {
    val dailyBeat = dailyBestMs != null && dailyBestMs <= dailyChallengeTargetMs
    val accent = Color(0xFF6B9E7A)
    val gold = Color(0xFFFFD54F)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White.copy(alpha = 0.1f))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.menu_stat_best),
            style = MaterialTheme.typography.labelMedium,
            color = Color.White.copy(alpha = 0.65f),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = bestReactionMs?.let { stringResource(R.string.menu_stat_ms_value, it) }
                ?: stringResource(R.string.menu_no_record),
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            color = if (bestReactionMs != null) Color.White else Color.White.copy(alpha = 0.5f),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ScoreStatCell(
                label = stringResource(R.string.menu_stat_today),
                value = dailyBestMs?.let { stringResource(R.string.menu_stat_ms_value, it) }
                    ?: "—",
                valueColor = when {
                    dailyBeat -> accent
                    dailyBestMs != null -> Color.White.copy(alpha = 0.9f)
                    else -> Color.White.copy(alpha = 0.45f)
                },
                modifier = Modifier.weight(1f),
                centered = true
            )
            ScoreStatCell(
                label = stringResource(R.string.menu_stat_goal_label, dailyChallengeTargetMs),
                value = goalStatusValue(
                    dailyBeat = dailyBeat,
                    dailyBestMs = dailyBestMs,
                    dailyChallengeTargetMs = dailyChallengeTargetMs
                ),
                valueColor = if (dailyBeat) gold else Color.White.copy(alpha = 0.75f),
                modifier = Modifier.weight(1f),
                centered = true
            )
        }

        if (streakDays > 0) {
            Spacer(modifier = Modifier.height(10.dp))
            ScoreStatCell(
                label = stringResource(R.string.menu_stat_streak),
                value = stringResource(R.string.streak_days, streakDays),
                valueColor = Color.White.copy(alpha = 0.88f),
                modifier = Modifier.fillMaxWidth(),
                centered = true
            )
        }

        if (topScores.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.menu_top_scores, formatTopScores(topScores)),
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.7f),
                lineHeight = 18.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun ScoreStatCell(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier,
    centered: Boolean = false
) {
    val align = if (centered) Alignment.CenterHorizontally else Alignment.Start
    Column(
        modifier = modifier,
        horizontalAlignment = align
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.55f),
            textAlign = if (centered) TextAlign.Center else TextAlign.Start
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = valueColor,
            textAlign = if (centered) TextAlign.Center else TextAlign.Start
        )
    }
}

private fun formatTopScores(scores: List<Int>): String =
    scores.take(3).joinToString(separator = " · ") { "${it}ms" }

@Composable
private fun goalStatusValue(
    dailyBeat: Boolean,
    dailyBestMs: Int?,
    dailyChallengeTargetMs: Int
): String {
    if (dailyBeat) return stringResource(R.string.menu_stat_goal_done)
    val best = dailyBestMs
    if (best != null && best > dailyChallengeTargetMs) {
        return stringResource(R.string.menu_stat_goal_gap, best - dailyChallengeTargetMs)
    }
    return stringResource(R.string.menu_stat_goal_pending)
}
