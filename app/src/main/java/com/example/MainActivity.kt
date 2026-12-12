package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.TheaterComedy
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.TheaterComedy
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.PrankMode
import com.example.ui.PrankViewModel
import com.example.ui.components.NoInternetAnimatedScreen
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.AlertPopupScreen
import com.example.ui.screens.FakeCallScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.MatrixScanScreen
import com.example.ui.screens.StudioHomeScreen
import com.example.ui.theme.PrankBoxTheme
import kotlinx.serialization.Serializable

@Serializable object RouteStudio
@Serializable object RouteHistory
@Serializable object RouteAbout
@Serializable object RouteFakeCall
@Serializable object RouteAlertPopup
@Serializable object RouteMatrixScan

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrankBoxTheme {
                PrankBoxRoot()
            }
        }
    }
}

@Composable
private fun PrankBoxRoot(
    viewModel: PrankViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDest = backStackEntry?.destination

    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()
    val forceOfflinePreview by viewModel.forceOfflinePreview.collectAsStateWithLifecycle()
    val showOfflineOverlay by viewModel.showOfflineOverlay.collectAsStateWithLifecycle()
    val logs by viewModel.logs.collectAsStateWithLifecycle()
    val hapticsEnabled by viewModel.hapticsEnabled.collectAsStateWithLifecycle()
    val soundEnabled by viewModel.soundEnabled.collectAsStateWithLifecycle()

    val isTopLevel = currentDest?.hasRoute<RouteStudio>() == true ||
        currentDest?.hasRoute<RouteHistory>() == true ||
        currentDest?.hasRoute<RouteAbout>() == true ||
        currentDest == null

    val isExpandedWidth = LocalConfiguration.current.screenWidthDp >= 700

    val studioLabel = stringResource(id = R.string.nav_studio)
    val historyLabel = stringResource(id = R.string.nav_history)
    val aboutLabel = stringResource(id = R.string.nav_about)

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (isTopLevel && !isExpandedWidth) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        NavigationBarItem(
                            selected = currentDest?.hasRoute<RouteStudio>() != false,
                            onClick = {
                                viewModel.triggerTickHaptic()
                                navController.navigate(RouteStudio) {
                                    popUpTo(RouteStudio) { inclusive = true }
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentDest?.hasRoute<RouteStudio>() != false) Icons.Rounded.TheaterComedy else Icons.Outlined.TheaterComedy,
                                    contentDescription = studioLabel
                                )
                            },
                            label = { Text(studioLabel) },
                            modifier = Modifier.testTag("nav_studio")
                        )
                        NavigationBarItem(
                            selected = currentDest?.hasRoute<RouteHistory>() == true,
                            onClick = {
                                viewModel.triggerTickHaptic()
                                navController.navigate(RouteHistory) {
                                    popUpTo(RouteStudio)
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentDest?.hasRoute<RouteHistory>() == true) Icons.Rounded.History else Icons.Outlined.History,
                                    contentDescription = historyLabel
                                )
                            },
                            label = { Text(historyLabel) },
                            modifier = Modifier.testTag("nav_history")
                        )
                        NavigationBarItem(
                            selected = currentDest?.hasRoute<RouteAbout>() == true,
                            onClick = {
                                viewModel.triggerTickHaptic()
                                navController.navigate(RouteAbout) {
                                    popUpTo(RouteStudio)
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentDest?.hasRoute<RouteAbout>() == true) Icons.Rounded.Info else Icons.Outlined.Info,
                                    contentDescription = aboutLabel
                                )
                            },
                            label = { Text(aboutLabel) },
                            modifier = Modifier.testTag("nav_about")
                        )
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isTopLevel && isExpandedWidth) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        NavigationRailItem(
                            selected = currentDest?.hasRoute<RouteStudio>() != false,
                            onClick = {
                                navController.navigate(RouteStudio) {
                                    popUpTo(RouteStudio) { inclusive = true }
                                    launchSingleTop = true
                                }
                            },
                            icon = { Icon(Icons.Rounded.TheaterComedy, contentDescription = studioLabel) },
                            label = { Text(studioLabel) }
                        )
                        NavigationRailItem(
                            selected = currentDest?.hasRoute<RouteHistory>() == true,
                            onClick = {
                                navController.navigate(RouteHistory) {
                                    popUpTo(RouteStudio)
                                    launchSingleTop = true
                                }
                            },
                            icon = { Icon(Icons.Rounded.History, contentDescription = historyLabel) },
                            label = { Text(historyLabel) }
                        )
                        NavigationRailItem(
                            selected = currentDest?.hasRoute<RouteAbout>() == true,
                            onClick = {
                                navController.navigate(RouteAbout) {
                                    popUpTo(RouteStudio)
                                    launchSingleTop = true
                                }
                            },
                            icon = { Icon(Icons.Rounded.Info, contentDescription = aboutLabel) },
                            label = { Text(aboutLabel) }
                        )
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = RouteStudio,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable<RouteStudio> {
                        StudioHomeScreen(
                            isOnline = isOnline,
                            hapticsEnabled = hapticsEnabled,
                            soundEnabled = soundEnabled,
                            totalPranksCount = logs.size,
                            onToggleHaptics = { viewModel.setHapticsEnabled(!hapticsEnabled) },
                            onToggleSound = { viewModel.setSoundEnabled(!soundEnabled) },
                            onPreviewOffline = { viewModel.toggleOfflinePreview() },
                            onOpenMode = { mode ->
                                viewModel.triggerTickHaptic()
                                when (mode) {
                                    PrankMode.FAKE_CALL -> navController.navigate(RouteFakeCall)
                                    PrankMode.ALERT_POPUP -> navController.navigate(RouteAlertPopup)
                                    PrankMode.MATRIX_SCAN -> navController.navigate(RouteMatrixScan)
                                }
                            }
                        )
                    }
                    composable<RouteHistory> {
                        HistoryScreen(
                            logs = logs,
                            onClearLogs = {
                                viewModel.triggerTickHaptic()
                                viewModel.clearHistory()
                            }
                        )
                    }
                    composable<RouteAbout> {
                        AboutScreen(
                            onPreviewOffline = { viewModel.toggleOfflinePreview() }
                        )
                    }
                    composable<RouteFakeCall> {
                        FakeCallScreen(
                            onBack = { navController.popBackStack() },
                            onPlayTone = { tone, ms -> viewModel.playClassicTone(tone, ms) },
                            onPulseVibration = { viewModel.triggerPulseVibration() },
                            onLogCompleted = { m, t, s, d -> viewModel.logPrank(m, t, s, d) }
                        )
                    }
                    composable<RouteAlertPopup> {
                        AlertPopupScreen(
                            onBack = { navController.popBackStack() },
                            onPlayTone = { tone, ms -> viewModel.playClassicTone(tone, ms) },
                            onPulseVibration = { viewModel.triggerPulseVibration() },
                            onLogCompleted = { m, t, s, d -> viewModel.logPrank(m, t, s, d) }
                        )
                    }
                    composable<RouteMatrixScan> {
                        MatrixScanScreen(
                            onBack = { navController.popBackStack() },
                            onPlayTone = { tone, ms -> viewModel.playClassicTone(tone, ms) },
                            onLogCompleted = { m, t, s, d -> viewModel.logPrank(m, t, s, d) }
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = showOfflineOverlay,
            enter = fadeIn() + scaleIn(initialScale = 0.96f),
            exit = fadeOut() + scaleOut(targetScale = 0.96f)
        ) {
            NoInternetAnimatedScreen(
                isPreviewMode = forceOfflinePreview,
                onRetry = { viewModel.retryConnection() },
                onContinueOffline = { viewModel.dismissOfflineOverlay() }
            )
        }
    }
}
