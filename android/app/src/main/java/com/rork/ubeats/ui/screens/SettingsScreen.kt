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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bluetooth
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Equalizer
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.HighQuality
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rork.ubeats.data.model.AudioQuality
import com.rork.ubeats.di.playerViewModel
import com.rork.ubeats.player.PlayerViewModel
import com.rork.ubeats.ui.theme.CharcoalElevated
import com.rork.ubeats.ui.theme.CoralPrimary
import com.rork.ubeats.ui.theme.MidnightBlack
import com.rork.ubeats.ui.theme.TextSecondary
import com.rork.ubeats.ui.theme.TextTertiary

@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: PlayerViewModel = playerViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var pushNotifications by remember { mutableStateOf(true) }
    var downloadOnWifi by remember { mutableStateOf(true) }
    var gaplessPlayback by remember { mutableStateOf(true) }
    var showQueueOnPlay by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlack)
            .statusBarsPadding(),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        // Top bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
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
                    text = "Settings",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Box(modifier = Modifier.size(40.dp))
            }
        }

        // Profile section
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(CharcoalElevated)
                    .clickable { }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(CoralPrimary.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = null,
                        tint = CoralPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Guest User",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Sign in to sync your library",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                    tint = TextTertiary,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        // Audio Quality section
        item {
            SettingsSectionHeader("Audio Quality")
        }
        item {
            AudioQualitySelector(
                currentQuality = state.audioQuality,
                onQualitySelected = { viewModel.setAudioQuality(it) }
            )
        }

        // Playback section
        item {
            SettingsSectionHeader("Playback")
        }
        item {
            SettingsRow(
                icon = Icons.Rounded.GraphicEq,
                title = "Equalizer",
                subtitle = "Adjust audio frequencies",
                onClick = { navController.navigate("equalizer") },
                trailing = {
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = TextTertiary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            )
        }
        item {
            SettingsToggleRow(
                icon = Icons.Rounded.HighQuality,
                title = "Gapless Playback",
                subtitle = "Seamless transitions between tracks",
                checked = gaplessPlayback,
                onToggle = { gaplessPlayback = it }
            )
        }
        item {
            SettingsToggleRow(
                icon = Icons.Rounded.Notifications,
                title = "Show Queue on Play",
                subtitle = "Open queue when starting a track",
                checked = showQueueOnPlay,
                onToggle = { showQueueOnPlay = it }
            )
        }

        // Downloads section
        item {
            SettingsSectionHeader("Downloads")
        }
        item {
            SettingsToggleRow(
                icon = Icons.Rounded.Download,
                title = "Download on Wi-Fi Only",
                subtitle = "Save mobile data",
                checked = downloadOnWifi,
                onToggle = { downloadOnWifi = it }
            )
        }

        // Notifications
        item {
            SettingsSectionHeader("Notifications")
        }
        item {
            SettingsToggleRow(
                icon = Icons.Rounded.Notifications,
                title = "Push Notifications",
                subtitle = "New releases and artist updates",
                checked = pushNotifications,
                onToggle = { pushNotifications = it }
            )
        }

        // Connectivity
        item {
            SettingsSectionHeader("Connectivity")
        }
        item {
            SettingsRow(
                icon = Icons.Rounded.Bluetooth,
                title = "Bluetooth & Chromecast",
                subtitle = "Connect to external devices",
                onClick = { },
                trailing = {
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = TextTertiary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            )
        }

        // About
        item {
            SettingsSectionHeader("About")
        }
        item {
            SettingsRow(
                icon = Icons.Rounded.Info,
                title = "About U Beats",
                subtitle = "Version 1.0.0",
                onClick = { },
                trailing = {
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = TextTertiary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            )
        }

        // Footer
        item {
            Text(
                text = "U Beats • Lossless Music Streaming\nAll music is royalty-free or licensed by independent artists.",
                style = MaterialTheme.typography.bodySmall,
                color = TextTertiary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp)
            )
        }
    }
}

@Composable
fun SettingsSectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelLarge,
        color = CoralPrimary,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
    )
}

@Composable
fun SettingsRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    trailing: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = TextSecondary,
            modifier = Modifier.size(24.dp)
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextTertiary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        trailing()
    }
}

@Composable
fun SettingsToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = TextSecondary,
            modifier = Modifier.size(24.dp)
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextTertiary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onToggle,
            colors = SwitchDefaults.colors(
                checkedThumbColor = MidnightBlack,
                checkedTrackColor = CoralPrimary,
                uncheckedThumbColor = TextTertiary,
                uncheckedTrackColor = CharcoalElevated
            )
        )
    }
}

@Composable
fun AudioQualitySelector(
    currentQuality: AudioQuality,
    onQualitySelected: (AudioQuality) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        AudioQuality.values().forEach { quality ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (currentQuality == quality) CoralPrimary.copy(alpha = 0.1f)
                        else CharcoalElevated
                    )
                    .clickable { onQualitySelected(quality) }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (currentQuality == quality) CoralPrimary
                            else androidx.compose.ui.graphics.Color.Transparent
                        )
                        .padding(4.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = quality.label,
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (currentQuality == quality) CoralPrimary else MaterialTheme.colorScheme.onSurface
                    )
                    if (quality.isLossless) {
                        Text(
                            text = "Lossless • ${quality.bitrate} kbps",
                            style = MaterialTheme.typography.bodySmall,
                            color = CoralPrimary.copy(alpha = 0.7f)
                        )
                    }
                }
                if (quality.isLossless) {
                    com.rork.ubeats.ui.components.QualityBadge(quality.label)
                }
            }
        }
    }
}
