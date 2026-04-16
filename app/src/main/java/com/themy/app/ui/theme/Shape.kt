package com.themy.app.ui.theme

import androidx.compose.material3.Shapes
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

/**
 * Shape tokens for Material3.
 *
 * M3 defines shapes on a scale from ExtraSmall → ExtraLarge.
 * Each component maps to a shape token:
 *   - Chips, TextFields → ExtraSmall/Small
 *   - Cards, Dialogs   → Medium/Large
 *   - BottomSheets, FAB extended → ExtraLarge
 *   - FAB (standard)   → Large
 *
 * NEVER hardcode shape values directly in a Composable.
 * Always use MaterialTheme.shapes.* so a design-system-wide change
 * only requires updating this one file.
 */
val AppShapes = Shapes(
    // Small interactive elements: chips, input fields, small buttons
    extraSmall = RoundedCornerShape(4.dp),
    small      = RoundedCornerShape(8.dp),
    // Cards, dialogs, menus
    medium     = RoundedCornerShape(12.dp),
    // Large containers, navigation drawers
    large      = RoundedCornerShape(16.dp),
    // FABs, bottom sheets, search bars
    extraLarge = RoundedCornerShape(28.dp),
)
