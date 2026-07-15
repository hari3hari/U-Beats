package com.rork.ubeats.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.QueueMusic
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rork.ubeats.data.MusicRepository
import com.rork.ubeats.di.playerViewModel
import com.rork.ubeats.player.PlayerViewModel
import com.rork.ubeats.ui.components.AlbumArt
import com.rork.ubeats.ui.components.TrackRowWithArt
import com.rork.ubeats.ui.theme.CharcoalCard
import com.rork.ubeats.ui.theme.CharcoalElevated
import com.rork.ubeats.ui.theme.CoralPrimary
import com.rork.ubeats.ui.theme.MidnightBlack
import com.rork.ubeats.ui.theme.TextSecondary
import com.rork.ubeats.ui.theme.TextTertiary

private data class LibraryTab(val title: String, val icon: ImageVector)

private val libraryTabs = listOf(
    LibraryTab("Playlists", Icons.Rounded.QueueMusic),
    LibraryTab("Liked", Icons.Rounded.Favorite),
    LibraryTab("Downloads", Icons.Rounded.Download)
)

@Composable
fun LibraryScreen(
    navController: NavController,
    viewModel: PlayerViewModel = playerViewModel()
) {
    val playerState by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }

    val playlists = MusicRepository.playlists
    val favoriteTracks = viewModel.getFavoriteTracks()
    val downloadedTracks = viewModel.getDownloadedTracks()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlack)
            .statusBarsPadding()
    ) {
        // Header
        Text(
            text = "Your Library",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
        )

        // Tabs
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 16.dp,
            containerColor = MidnightBlack,
            contentColor = CoralPrimary,
            divider = {},
            indicator = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            libraryTabs.forEachIndexed { index, tab ->
                val isSelected = selectedTab == index
                Tab(
                    selected = isSelected,
                    onClick = { selectedTab = index },
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    if (isSelected) CoralPrimary.copy(alpha = 0.15f)
                                    else CharcoalElevated
                                )
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = null,
                                tint = if (isSelected) CoralPrimary else TextTertiary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = tab.title,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected) CoralPrimary else TextSecondary
                            )
                        }
                    }
                )
            }
        }

        when (selectedTab) {
            0 -> PlaylistsContent(playlists, navController, viewModel)
            1 -> TracksListContent(
                tracks = favoriteTracks,
                emptyMessage = "No liked songs yet",
                emptyHint = "Tap the heart on any song",
                playerState = playerState,
                viewModel = viewModel
            )
            2 -> TracksListContent(
                tracks = downloadedTracks,
                emptyMessage = "No downloads yet",
                emptyHint = "Download songs for offline listening",
                playerState = playerState,
                viewModel = viewModel
            )
        }
    }
}

@Composable
private fun PlaylistsContent(
    playlists: List<com.rork.ubeats.data.model.Playlist>,
    navController: NavController,
    viewModel: PlayerViewModel
) {
    LazyColumn(
        contentPadding = PaddingValues(bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Quick access grid items
        item {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickAccessRow(
                    icon = Icons.Rounded.Favorite,
                    label = "Liked Songs",
                    count = viewModel.getFavoriteTracks().size,
                    gradient = Brush.horizontalGradient(
                        colors = listOf(CoralPrimary, CoralPrimary.copy(alpha = 0.5f))
                    ),
                    onClick = { /* switch to liked tab */ }
                )
                QuickAccessRow(
                    icon = Icons.Rounded.Download,
                    label = "Downloaded",
                    count = viewModel.getDownloadedTracks().size,
                    gradient = Brush.horizontalGradient(
                        colors = listOf(TextTertiary, CharcoalElevated)
                    ),
                    onClick = { }
                )
            }
        }

        item {
            Text(
                text = "Your playlists",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
            )
        }

        items(playlists) { playlist ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate("playlist/${playlist.id}") }
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AlbumArt(
                    url = playlist.coverUrl,
                    cornerRadius = 8,
                    modifier = Modifier.size(52.dp)
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = playlist.title,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Playlist • ${playlist.trackCount} songs",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickAccessRow(
    icon: ImageVector,
    label: String,
    count: Int,
    gradient: Brush,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .background(CharcoalElevated)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(gradient),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = androidx.compose.ui.graphics.Color.White,
                modifier = Modifier.size(22.dp)
            )
        }
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "$count songs",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun TracksListContent(
    tracks: List<com.rork.ubeats.data.model.Track>,
    emptyMessage: String,
    emptyHint: String,
    playerState: com.rork.ubeats.player.PlayerUiState,
    viewModel: PlayerViewModel
) {
    if (tracks.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(40.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Rounded.LibraryMusic,
                contentDescription = null,
                tint = TextTertiary,
                modifier = Modifier.size(48.dp)
            )
            Text(
                text = emptyMessage,
                style = MaterialTheme.typography.titleMedium,
                color = TextSecondary,
                modifier = Modifier.padding(top = 12.dp)
            )
            Text(
                text = emptyHint,
                style = MaterialTheme.typography.bodySmall,
                color = TextTertiary,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(bottom = 100.dp, top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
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
