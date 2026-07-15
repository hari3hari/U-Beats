package com.rork.ubeats.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rork.ubeats.data.MusicRepository
import com.rork.ubeats.data.model.Track
import com.rork.ubeats.di.playerViewModel
import com.rork.ubeats.player.PlayerViewModel
import com.rork.ubeats.ui.components.TrackRow
import com.rork.ubeats.ui.components.TrackRowWithArt
import com.rork.ubeats.ui.theme.MidnightBlack
import com.rork.ubeats.ui.theme.TextSecondary

/**
 * Generic track list screen used for Trending and New Releases.
 */
@Composable
fun TrackListScreen(
    title: String,
    tracks: List<Track>,
    navController: NavController,
    viewModel: PlayerViewModel = playerViewModel(),
    showIndex: Boolean = true
) {
    val playerState by viewModel.uiState.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlack)
            .statusBarsPadding(),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        if (showIndex) {
            itemsIndexed(tracks) { index, track ->
                TrackRow(
                    track = track,
                    index = index,
                    isPlaying = playerState.currentTrack?.id == track.id && playerState.isPlaying,
                    isFavorite = viewModel.isFavorite(track.id),
                    isDownloaded = viewModel.isDownloaded(track.id),
                    onPlay = { viewModel.playTrack(track, tracks, index) },
                    onToggleFavorite = { viewModel.toggleFavorite(track.id) },
                    onMore = { }
                )
            }
        } else {
            items(tracks) { track ->
                TrackRowWithArt(
                    track = track,
                    isPlaying = playerState.currentTrack?.id == track.id && playerState.isPlaying,
                    isFavorite = viewModel.isFavorite(track.id),
                    isDownloaded = viewModel.isDownloaded(track.id),
                    onPlay = { viewModel.playTrack(track, tracks) },
                    onToggleFavorite = { viewModel.toggleFavorite(track.id) }
                )
            }
        }
    }
}

@Composable
fun TrendingScreen(navController: NavController, viewModel: PlayerViewModel = playerViewModel()) {
    TrackListScreen(
        title = "Trending Now",
        tracks = MusicRepository.getTrending(),
        navController = navController,
        viewModel = viewModel
    )
}

@Composable
fun NewReleasesScreen(navController: NavController, viewModel: PlayerViewModel = playerViewModel()) {
    TrackListScreen(
        title = "New Releases",
        tracks = MusicRepository.getNewReleases(),
        navController = navController,
        viewModel = viewModel,
        showIndex = false
    )
}
