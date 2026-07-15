package com.rork.ubeats.ui.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rork.ubeats.di.playerViewModel
import com.rork.ubeats.player.PlayerViewModel
import com.rork.ubeats.ui.components.BottomNavBar
import com.rork.ubeats.ui.components.MiniPlayer
import com.rork.ubeats.ui.screens.AlbumDetailScreen
import com.rork.ubeats.ui.screens.AlbumsScreen
import com.rork.ubeats.ui.screens.ArtistDetailScreen
import com.rork.ubeats.ui.screens.ArtistsScreen
import com.rork.ubeats.ui.screens.EqualizerScreen
import com.rork.ubeats.ui.screens.FavoritesScreen
import com.rork.ubeats.ui.screens.FullPlayerScreen
import com.rork.ubeats.ui.screens.HomeScreen
import com.rork.ubeats.ui.screens.LibraryScreen
import com.rork.ubeats.ui.screens.NewReleasesScreen
import com.rork.ubeats.ui.screens.PlaylistDetailScreen
import com.rork.ubeats.ui.screens.SearchScreen
import com.rork.ubeats.ui.screens.SettingsScreen
import com.rork.ubeats.ui.screens.TrendingScreen
import com.rork.ubeats.ui.theme.MidnightBlack

private val bottomNavRoutes = setOf("home", "search", "library", "favorites")

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel = playerViewModel()
    val playerState by viewModel.uiState.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val isFullPlayer = currentRoute == "player"

    Box(modifier = Modifier.fillMaxSize().background(MidnightBlack)) {
        Scaffold(
            containerColor = MidnightBlack,
            bottomBar = {
                if (!isFullPlayer) {
                    Column {
                        // Mini player
                        val track = playerState.currentTrack
                        if (track != null) {
                            val progress = if (playerState.durationMs > 0) {
                                (playerState.positionMs.toFloat() / playerState.durationMs.toFloat())
                                    .coerceIn(0f, 1f)
                            } else 0f
                            MiniPlayer(
                                track = track,
                                isPlaying = playerState.isPlaying,
                                progress = progress,
                                onPlayPause = { viewModel.togglePlayPause() },
                                onNext = { viewModel.next() },
                                onOpenFullPlayer = {
                                    viewModel.setFullPlayerVisible(true)
                                    navController.navigate("player")
                                }
                            )
                        }

                        // Bottom nav
                        if (currentRoute in bottomNavRoutes) {
                            BottomNavBar(
                                currentRoute = currentRoute,
                                onNavigate = { route ->
                                    if (route != currentRoute) {
                                        navController.navigate(route) {
                                            popUpTo("home") { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = Modifier.fillMaxSize()
            ) {
                composable("home") {
                    HomeScreen(navController = navController, viewModel = viewModel)
                }
                composable("search") {
                    SearchScreen(navController = navController, viewModel = viewModel)
                }
                composable("library") {
                    LibraryScreen(navController = navController, viewModel = viewModel)
                }
                composable("favorites") {
                    FavoritesScreen(navController = navController, viewModel = viewModel)
                }
                composable("player") {
                    FullPlayerScreen(navController = navController, viewModel = viewModel)
                }
                composable("settings") {
                    SettingsScreen(navController = navController, viewModel = viewModel)
                }
                composable("equalizer") {
                    EqualizerScreen(navController = navController)
                }
                composable("trending") {
                    TrendingScreen(navController = navController, viewModel = viewModel)
                }
                composable("new_releases") {
                    NewReleasesScreen(navController = navController, viewModel = viewModel)
                }
                composable("albums") {
                    AlbumsScreen(navController = navController)
                }
                composable("artists") {
                    ArtistsScreen(navController = navController)
                }
                composable(
                    route = "album/{albumId}",
                    arguments = listOf(navArgument("albumId") { type = NavType.StringType })
                ) { entry ->
                    val albumId = entry.arguments?.getString("albumId") ?: ""
                    AlbumDetailScreen(
                        albumId = albumId,
                        navController = navController,
                        viewModel = viewModel
                    )
                }
                composable(
                    route = "artist/{artistId}",
                    arguments = listOf(navArgument("artistId") { type = NavType.StringType })
                ) { entry ->
                    val artistId = entry.arguments?.getString("artistId") ?: ""
                    ArtistDetailScreen(
                        artistId = artistId,
                        navController = navController,
                        viewModel = viewModel
                    )
                }
                composable(
                    route = "playlist/{playlistId}",
                    arguments = listOf(navArgument("playlistId") { type = NavType.StringType })
                ) { entry ->
                    val playlistId = entry.arguments?.getString("playlistId") ?: ""
                    PlaylistDetailScreen(
                        playlistId = playlistId,
                        navController = navController,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}
