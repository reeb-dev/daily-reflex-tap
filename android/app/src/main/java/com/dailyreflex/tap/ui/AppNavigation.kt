package com.dailyreflex.tap.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Alignment
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dailyreflex.tap.ads.AdsManager
import com.dailyreflex.tap.data.AppThemeKind
import com.dailyreflex.tap.feedback.SoundFeedback
import com.dailyreflex.tap.game.ReflexViewModel
import com.dailyreflex.tap.review.ReviewPromptManager

private enum class AppScreen { Menu, Game, Records }

@Composable
fun AppNavigation(
    viewModel: ReflexViewModel,
    adsManager: AdsManager,
    adsCallbacks: GameAdsCallbacks,
    soundFeedback: SoundFeedback,
    reviewPromptManager: ReviewPromptManager,
    onSessionStart: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    var screen by rememberSaveable { mutableStateOf(AppScreen.Menu) }

    when (screen) {
        AppScreen.Menu -> Column(
            modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            MenuScreen(
                bestReactionMs = uiState.bestReactionMs,
                streakDays = uiState.streakDays,
                dailyChallengeTargetMs = uiState.dailyChallengeTargetMs,
                dailyBestMs = uiState.dailyBestMs,
                localLeaderboard = uiState.localLeaderboard,
                appTheme = uiState.appTheme,
                onThemeSelected = { viewModel.setTheme(it) },
                totalRoundsPlayed = uiState.totalRoundsPlayed,
                unlockedAchievementKeys = uiState.unlockedAchievementKeys,
                onOpenRecords = { screen = AppScreen.Records },
                onStart = {
                    onSessionStart()
                    adsManager.loadAll()
                    viewModel.resetSession()
                    viewModel.onSessionStarted()
                    screen = AppScreen.Game
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            MenuBannerAd(modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
        }
        AppScreen.Records -> Column(
            modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            RecordsScreen(
                bestReactionMs = uiState.bestReactionMs,
                streakDays = uiState.streakDays,
                dailyChallengeTargetMs = uiState.dailyChallengeTargetMs,
                dailyBestMs = uiState.dailyBestMs,
                totalRoundsPlayed = uiState.totalRoundsPlayed,
                localLeaderboard = uiState.localLeaderboard,
                unlockedAchievementKeys = uiState.unlockedAchievementKeys,
                appTheme = uiState.appTheme,
                onBack = {
                    screen = AppScreen.Menu
                    viewModel.refreshBest()
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            MenuBannerAd(modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
        }
        AppScreen.Game -> GameRoute(
            viewModel = viewModel,
            adsCallbacks = adsCallbacks,
            soundFeedback = soundFeedback,
            reviewPromptManager = reviewPromptManager,
            onBackToMenu = {
                screen = AppScreen.Menu
                viewModel.refreshBest()
            },
            modifier = modifier
        )
    }
}
