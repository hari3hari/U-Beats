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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rork.ubeats.data.MusicRepository
import com.rork.ubeats.data.model.Album
import com.rork.ubeats.data.model.Artist
import com.rork.ubeats.data.model.Track
import com.rork.ubeats.di.playerViewModel
import com.rork.ubeats.player.PlayerViewModel
import com.rork.ubeats.ui.components.AlbumCard
import com.rork.ubeats.ui.components.ArtistCard
import com.rork.ubeats.ui.components.FeaturedBanner
import com.rork.ubeats.ui.components.TrackRowWithArt
import com.rork.ubeats.ui.theme.CharcoalSurface
import com.rork.ubeats.ui.theme.CoralPrimary
import com.rork.ubeats.ui.theme.MidnightBlack
import com.rork.ubeats.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: PlayerViewModel = playerViewModel()
) {
    val playerState by viewModel.uiState.collectAsState()

    val trending = MusicRepository.getTrending()
    val newReleases = MusicRepository.getNewReleases()
    val featuredAlbums = MusicRepository.getFeaturedAlbums()
    val allArtists = MusicRepository.artists

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlack)
            .statusBarsPadding(),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Good evening",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                    Text(
                        text = "U Beats",
                        style = MaterialTheme.typography.displayLarge,
                        color = CoralPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(onClick = { navController.navigate("equalizer") }) {
                        Icon(
                            imageVector = Icons.Rounded.GraphicEq,
                            contentDescription = "Equalizer",
                            tint = CoralPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    IconButton(onClick = { navController.navigate("settings") }) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "Settings",
                            tint = TextSecondary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }

        // Featured banners
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(featuredAlbums) { album ->
                    FeaturedBanner(
                        title = album.title,
                        subtitle = album.artistName,
                        artUrl = album.coverUrl,
                        onClick = { navController.navigate("album/${album.id}") }
                    )
                }
            }
        }

        // Trending Now
        item {
            SectionHeader(
                title = "Trending Now",
                subtitle = "What everyone's listening to",
                onSeeAll = { navController.navigate("trending") }
            )
        }
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(trending.take(6)) { track ->
                    AlbumCard(
                        title = track.title,
                        subtitle = track.artistName,
                        artUrl = track.albumArtUrl,
                        cardWidth = 140,
                        onClick = {
                            viewModel.playTrack(track, trending)
                        }
                    )
                }
            }
        }

        // New Releases
        item {
            SectionHeader(
                title = "New Releases",
                subtitle = "Fresh tracks just dropped",
                onSeeAll = { navController.navigate("new_releases") }
            )
        }
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(newReleases) { track ->
                    AlbumCard(
                        title = track.title,
                        subtitle = track.artistName,
                        artUrl = track.albumArtUrl,
                        cardWidth = 140,
                        onClick = {
                            viewModel.playTrack(track, newReleases)
                        }
                    )
                }
            }
        }

        // Featured Albums
        item {
            SectionHeader(
                title = "Featured Albums",
                subtitle = "Curated collections for you",
                onSeeAll = { navController.navigate("albums") }
            )
        }
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(featuredAlbums) { album ->
                    AlbumCard(
                        title = album.title,
                        subtitle = album.artistName,
                        artUrl = album.coverUrl,
                        cardWidth = 160,
                        onClick = { navController.navigate("album/${album.id}") }
                    )
                }
            }
        }

        // Top Tracks list
        item {
            SectionHeader(
                title = "Top Tracks",
                subtitle = "Most played this week",
                onSeeAll = { navController.navigate("trending") }
            )
        }
        items(trending.take(5)) { track ->
            TrackRowWithArt(
                track = track,
                isPlaying = playerState.currentTrack?.id == track.id && playerState.isPlaying,
                isFavorite = viewModel.isFavorite(track.id),
                isDownloaded = viewModel.isDownloaded(track.id),
                onPlay = { viewModel.playTrack(track, trending) },
                onToggleFavorite = { viewModel.toggleFavorite(track.id) }
            )
        }

        // Featured Artists
        item {
            SectionHeader(
                title = "Artists You Should Know",
                subtitle = "Discover new sounds",
                onSeeAll = { navController.navigate("artists") }
            )
        }
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(allArtists) { artist ->
                    ArtistCard(
                        name = artist.name,
                        artUrl = artist.imageUrl,
                        cardSize = 110,
                        onClick = { navController.navigate("artist/${artist.id}") }
                    )
                }
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String = "",
    onSeeAll: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (subtitle.isNotEmpty()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
        if (onSeeAll != null) {
            Text(
                text = "See All",
                style = MaterialTheme.typography.labelMedium,
                color = CoralPrimary,
                modifier = Modifier.clickable(onClick = onSeeAll)
            )
        }
    }
}
