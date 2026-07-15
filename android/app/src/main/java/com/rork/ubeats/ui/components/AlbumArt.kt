package com.rork.ubeats.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.rork.ubeats.ui.theme.CharcoalCard
import com.rork.ubeats.ui.theme.CoralPrimary
import com.rork.ubeats.ui.theme.coralGradient

/**
 * Album art with placeholder gradient when no image is available.
 */
@Composable
fun AlbumArt(
    url: String,
    modifier: Modifier = Modifier,
    cornerRadius: Int = 12,
    contentScale: ContentScale = ContentScale.Crop
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius.toFloat()))
            .background(CharcoalCard)
    ) {
        if (url.isNotBlank()) {
            AsyncImage(
                model = url,
                contentDescription = null,
                contentScale = contentScale,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(coralGradient()),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.MusicNote,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

/**
 * Album art with a specific seed-based gradient placeholder.
 */
@Composable
fun AlbumArtPlaceholder(
    seed: String,
    modifier: Modifier = Modifier,
    cornerRadius: Int = 12
) {
    val gradient = Brush.linearGradient(
        colors = listOf(
            CoralPrimary.copy(alpha = 0.7f + (seed.hashCode() % 30) / 100f),
            CoralPrimary.copy(alpha = 0.4f + (seed.hashCode() % 20) / 100f)
        )
    )
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius.toFloat()))
            .background(gradient),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Rounded.MusicNote,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.size(24.dp)
        )
    }
}
