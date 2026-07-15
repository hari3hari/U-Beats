package com.rork.ubeats.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Core palette — deep dark with vibrant coral-orange accents
val MidnightBlack = Color(0xFF0A0A0F)
val CharcoalDark = Color(0xFF121218)
val CharcoalSurface = Color(0xFF1A1A24)
val CharcoalElevated = Color(0xFF22222E)
val CharcoalCard = Color(0xFF282833)

val CoralPrimary = Color(0xFFFF6B6B)
val CoralLight = Color(0xFFFF8E53)
val CoralDeep = Color(0xFFE84545)

val AmberAccent = Color(0xFFFFC048)
val VioletAccent = Color(0xFF9B59B6)

val TextPrimary = Color(0xFFF5F5F7)
val TextSecondary = Color(0xFF9E9EA8)
val TextTertiary = Color(0xFF6B6B76)

val DividerColor = Color(0xFF2A2A36)
val StrokeColor = Color(0xFF33333F)

val GradientStart = Color(0xFFFF6B6B)
val GradientEnd = Color(0xFFFF8E53)

val FavoriteRed = Color(0xFFFF4757)
val DownloadGreen = Color(0xFF2ED573)

fun coralGradient(): Brush = Brush.linearGradient(
    colors = listOf(GradientStart, GradientEnd)
)

fun coralVerticalGradient(): Brush = Brush.verticalGradient(
    colors = listOf(CoralPrimary, CoralDeep)
)

fun darkGradient(): Brush = Brush.verticalGradient(
    colors = listOf(CharcoalSurface, MidnightBlack)
)
