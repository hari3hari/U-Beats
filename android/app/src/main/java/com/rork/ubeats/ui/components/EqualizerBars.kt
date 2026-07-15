package com.rork.ubeats.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.rork.ubeats.ui.theme.CoralPrimary

/**
 * Animated equalizer bars — shown when a track is playing.
 */
@Composable
fun EqualizerBars(
    modifier: Modifier = Modifier,
    barColor: Color = CoralPrimary,
    barCount: Int = 4
) {
    val transition = rememberInfiniteTransition(label = "eq_transition")

    Row(
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.Bottom,
        modifier = modifier.height(16.dp)
    ) {
        repeat(barCount) { index ->
            val animatedHeight by transition.animateFloat(
                initialValue = 0.3f + (index % 3) * 0.15f,
                targetValue = when (index % 4) {
                    0 -> 0.9f
                    1 -> 0.4f
                    2 -> 1.0f
                    else -> 0.6f
                },
                animationSpec = infiniteRepeatable(
                    animation = tween(
                        durationMillis = 400 + index * 120,
                        easing = FastOutSlowInEasing
                    ),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "eq_bar_$index"
            )
            Spacer(
                modifier = Modifier
                    .width(3.dp)
                    .height((animatedHeight * 16).dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(barColor)
            )
        }
    }
}
