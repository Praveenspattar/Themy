package com.themy.app.ui.tokens

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Elevation — custom semantic elevation tokens.
 *
 * M3 uses surface tint (a color overlay) instead of shadows as the primary
 * way to convey elevation. However, elevation Dp values are still relevant
 * for the ElevatedCard/ElevatedButton tonal surface tint calculation.
 *
 * Having named tokens (card = 2.dp, dialog = 6.dp) ensures all cards in
 * the app feel visually consistent without memorising dp values.
 */
data class Elevation(
    val none      : Dp = 0.dp,
    val level1    : Dp = 1.dp,   // Subtle lift — list items, text fields on surface
    val card      : Dp = 2.dp,   // Standard card elevation
    val level3    : Dp = 4.dp,   // Raised elements — bottom bars filled
    val dialog    : Dp = 6.dp,   // Modal dialogs, bottom sheets
    val fab       : Dp = 8.dp,   // Floating action button
    val appBar    : Dp = 4.dp,   // Top app bar when scrolled
    val navigation: Dp = 3.dp,   // Navigation bar / rail
)

/**
 * CompositionLocal for [Elevation].
 * Accessed via `AppTheme.elevations` — see AppTheme.kt.
 */
val LocalElevations = compositionLocalOf { Elevation() }
