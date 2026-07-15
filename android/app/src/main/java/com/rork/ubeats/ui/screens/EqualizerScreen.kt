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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rork.ubeats.ui.components.EqualizerBars
import com.rork.ubeats.ui.theme.CharcoalElevated
import com.rork.ubeats.ui.theme.CoralPrimary
import com.rork.ubeats.ui.theme.MidnightBlack
import com.rork.ubeats.ui.theme.TextSecondary
import com.rork.ubeats.ui.theme.TextTertiary

private data class EqualizerBand(
    val frequency: String,
    val initialGain: Float
)

private val bands = listOf(
    EqualizerBand("60 Hz", 0f),
    EqualizerBand("230 Hz", 0f),
    EqualizerBand("910 Hz", 0f),
    EqualizerBand("3.6 kHz", 0f),
    EqualizerBand("14 kHz", 0f)
)

private data class Preset(
    val name: String,
    val gains: List<Float>
)

private val presets = listOf(
    Preset("Flat", listOf(0f, 0f, 0f, 0f, 0f)),
    Preset("Bass Boost", listOf(8f, 4f, 0f, 0f, 0f)),
    Preset("Treble Boost", listOf(0f, 0f, 0f, 4f, 8f)),
    Preset("Vocal", listOf(-2f, 2f, 6f, 2f, -2f)),
    Preset("Electronic", listOf(6f, -2f, 0f, 2f, 6f)),
    Preset("Classical", listOf(4f, 2f, 0f, 2f, 4f)),
    Preset("Lo-Fi", listOf(6f, 2f, -2f, 0f, -2f))
)

@Composable
fun EqualizerScreen(
    navController: NavController
) {
    var bandGains by remember { mutableStateOf(bands.map { it.initialGain }) }
    var selectedPreset by remember { mutableStateOf(0) }
    var isEnabled by remember { mutableStateOf(true) }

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
                    text = "Equalizer",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                IconButton(onClick = {
                    bandGains = bands.map { it.initialGain }
                    selectedPreset = 0
                }) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Reset",
                        tint = TextSecondary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }

        // Animated equalizer visual
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    EqualizerBars(
                        barCount = 7,
                        modifier = Modifier.height(32.dp)
                    )
                    Text(
                        text = if (isEnabled) "Active" else "Disabled",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isEnabled) CoralPrimary else TextTertiary
                    )
                }
            }
        }

        // Presets
        item {
            Text(
                text = "Presets",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
            )
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                presets.take(4).forEachIndexed { index, preset ->
                    PresetChip(
                        name = preset.name,
                        isSelected = selectedPreset == index,
                        onClick = {
                            selectedPreset = index
                            bandGains = preset.gains
                        }
                    )
                }
            }
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                presets.drop(4).forEachIndexed { index, preset ->
                    val actualIndex = index + 4
                    PresetChip(
                        name = preset.name,
                        isSelected = selectedPreset == actualIndex,
                        onClick = {
                            selectedPreset = actualIndex
                            bandGains = preset.gains
                        }
                    )
                }
            }
        }

        // Band sliders
        item {
            Text(
                text = "Frequency Bands",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
            )
        }

        items(bands.size) { index ->
            BandSlider(
                label = bands[index].frequency,
                gain = bandGains[index],
                onValueChange = { newValue ->
                    bandGains = bandGains.toMutableList().also { it[index] = newValue }
                    selectedPreset = -1
                }
            )
        }

        // Apply button
        item {
            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = CoralPrimary,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(30.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp)
                    .height(50.dp)
            ) {
                Text(
                    text = "Apply Settings",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun PresetChip(
    name: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) CoralPrimary else CharcoalElevated)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.labelMedium,
            color = if (isSelected) Color.White else TextSecondary
        )
    }
}

@Composable
private fun BandSlider(
    label: String,
    gain: Float,
    onValueChange: (Float) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary,
            modifier = Modifier.width(60.dp)
        )
        Slider(
            value = gain,
            onValueChange = onValueChange,
            valueRange = -12f..12f,
            colors = SliderDefaults.colors(
                thumbColor = CoralPrimary,
                activeTrackColor = CoralPrimary,
                inactiveTrackColor = CoralPrimary.copy(alpha = 0.2f)
            ),
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "%+.1f".format(gain),
            style = MaterialTheme.typography.labelMedium,
            color = if (gain != 0f) CoralPrimary else TextTertiary,
            textAlign = TextAlign.End,
            modifier = Modifier.width(50.dp)
        )
    }
}
