package com.example.lanmusicplayer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState  // 🔥 导入扩展函数
import androidx.navigation.compose.rememberNavController
import com.example.lanmusicplayer.ui.components.BottomNavigationBar
import com.example.lanmusicplayer.ui.components.MiniPlayer
import com.example.lanmusicplayer.ui.screens.*
import com.example.lanmusicplayer.ui.theme.LanMusicPlayerTheme
import com.example.lanmusicplayer.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LanMusicPlayerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MusicPlayerApp()
                }
            }
        }
    }
}

@Composable
fun MusicPlayerApp(
    viewModel: MainViewModel = viewModel()
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination: NavDestination? = navBackStackEntry?.destination

    val showBottomBar = currentDestination?.route != Screen.Player.route
    val showMiniPlayer = currentDestination?.route != Screen.Player.route && viewModel.currentMusic.value != null

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController = navController,
                startDestination = Screen.Discover.route,
                modifier = Modifier.weight(1f)
            ) {
                composable(Screen.Discover.route) {
                    DiscoverScreen(
                        onPlayClick = { music -> viewModel.playMusic(music) },
                        onNavigateToPlayer = { navController.navigate(Screen.Player.route) }
                    )
                }
                composable(Screen.Library.route) {
                    LibraryScreen(
                        onPlayClick = { music -> viewModel.playMusic(music) },
                        onNavigateToPlayer = { navController.navigate(Screen.Player.route) }
                    )
                }
                composable(Screen.Devices.route) {
                    DevicesScreen()
                }
                composable(Screen.Player.route) {
                    PlayerScreen(
                        viewModel = viewModel,
                        onBack = { navController.popBackStack() }
                    )
                }
            }

            if (showMiniPlayer) {
                MiniPlayer(
                    viewModel = viewModel,
                    onNavigateToPlayer = { navController.navigate(Screen.Player.route) }
                )
            }
        }

        if (showBottomBar) {
            BottomNavigationBar(
                currentRoute = currentDestination?.route ?: Screen.Discover.route,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(Screen.Discover.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}

sealed class Screen(val route: String) {
    object Discover : Screen("discover")
    object Library : Screen("library")
    object Devices : Screen("devices")
    object Player : Screen("player")
}