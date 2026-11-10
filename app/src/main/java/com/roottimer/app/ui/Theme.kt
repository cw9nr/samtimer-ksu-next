package com.roottimer.app.ui

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Modern Cyber/Tactical Dark Palette
val Bg = Color(0xFF090B0E)
val Surface1 = Color(0xFF13171F)
val Surface2 = Color(0xFF1C222D)
val Surface3 = Color(0xFF262E3D)

val CardBorder = Color(0xFF232A38)
val CardBorderActive = Color(0xFF384357)

// Emerald Accent & Variants
val Accent = Color(0xFF10B981)          // Emerald 500
val AccentBright = Color(0xFF34D399)    // Emerald 400
val AccentDim = Color(0xFF059669)       // Emerald 600
val AccentGlow = Color(0x3310B981)      // 20% Alpha emerald glow
val OnAccent = Color(0xFF021C13)

// Secondary Cyan / Electric Blue for accents
val NeonCyan = Color(0xFF06B6D4)

// State colors
val Danger = Color(0xFFF43F5E)          // Rose 500
val DangerGlow = Color(0x33F43F5E)
val Warn = Color(0xFFF59E0B)            // Amber 500
val WarnGlow = Color(0x33F59E0B)

val TextPrimary = Color(0xFFF1F5F9)     // Slate 100
val TextSecondary = Color(0xFF94A3B8)   // Slate 400
val TextMuted = Color(0xFF64748B)       // Slate 500

val TermBg = Color(0xFF07090C)
val TermHeader = Color(0xFF0E131A)

val PrimaryGradient = Brush.horizontalGradient(
    colors = listOf(Color(0xFF10B981), Color(0xFF059669))
)

val RunningGradient = Brush.horizontalGradient(
    colors = listOf(Color(0xFF0D9488), Color(0xFF0284C7))
)

val RootTimerColors = darkColorScheme(
    primary = Accent,
    onPrimary = OnAccent,
    primaryContainer = Color(0xFF064E3B),
    onPrimaryContainer = AccentBright,
    secondary = NeonCyan,
    onSecondary = Color(0xFF082F49),
    background = Bg,
    onBackground = TextPrimary,
    surface = Surface1,
    onSurface = TextPrimary,
    surfaceVariant = Surface2,
    onSurfaceVariant = TextSecondary,
    outline = CardBorder,
    outlineVariant = CardBorderActive,
    error = Danger,
    onError = Color(0xFF2A0A0A),
)
