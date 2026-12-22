package com.devilai.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.devilai.app.ui.screens.HomeScreen
import com.devilai.app.ui.screens.HomeViewModel
import com.devilai.app.ui.screens.SettingsScreen
import com.devilai.app.ui.screens.MemoryScreen
import com.devilai.app.ui.screens.VoiceScreen

object Routes {
    const val HOME = "home"
    const val SETTINGS = "settings"
    const val MEMORY = "memory"
    const val VOICE = "voice"
}

@Composable
fun AppNavigation(viewModel: HomeViewModel) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToSettings = { nav.navigate(Routes.SETTINGS) },
                onNavigateToMemory = { nav.navigate(Routes.MEMORY) },
                onNavigateToVoice = { nav.navigate(Routes.VOICE) },
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(viewModel = viewModel, onBack = { nav.popBackStack() })
        }
        composable(Routes.MEMORY) {
            MemoryScreen(onBack = { nav.popBackStack() })
        }
        composable(Routes.VOICE) {
            VoiceScreen(onBack = { nav.popBackStack() })
        }
    }
}
