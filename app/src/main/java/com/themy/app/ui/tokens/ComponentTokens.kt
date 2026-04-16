package com.themy.app.ui.tokens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * ComponentTokens — component-level design tokens.
 *
 * ── MATERIAL TOKENS vs CUSTOM TOKENS ─────────────────────────────────────────
 * Material3 internally has a token system (e.g. FilledButton.Container.Color).
 * These internal tokens flow through the component to its visual output.
 * We can override them via component-specific parameters or ButtonDefaults.
 *
 * ComponentTokens here is for APP-LEVEL component standards:
 *   "All buttons in Themy use 100.dp corner radius and 40.dp min height"
 *   "All cards have 12.dp corner radius and 16.dp padding"
 *
 * This is the layer between your design system and Material's components.
 * Put things here that should be consistent across ALL button usages,
 * not on individual call sites.
 *
 * ── WHEN TO CREATE NEW TOKENS vs REUSE MaterialTheme ─────────────────────────
 * Use MaterialTheme when:
 *   → It's a structural color role (primary, surface, error)
 *   → It's a standard M3 component behavior
 *
 * Create a custom token when:
 *   → M3 doesn't have this concept (semantic colors, custom spacing scale)
 *   → You want a component standard (all cards have the same padding)
 *   → You're building a custom component (not from M3 library)
 */
data class ButtonTokens(
    /** Fully rounded corners following M3 FAB/Button spec */
    val cornerRadius       : Dp           = 100.dp,
    /** Minimum touch target height (accessibility guideline: ≥ 48dp) */
    val minHeight          : Dp           = 48.dp,
    /** Horizontal padding inside the button */
    val horizontalPadding  : Dp           = 24.dp,
    /** Space between icon and label in icon buttons */
    val iconSpacing        : Dp           = 8.dp,
)

data class CardTokens(
    /** Standard card corner radius matching AppShapes.medium */
    val cornerRadius       : Dp           = 12.dp,
    /** Internal content padding for all cards */
    val contentPadding     : Dp           = 16.dp,
    /** Standard card elevation (uses surface tint in M3) */
    val elevation          : Dp           = 2.dp,
)

data class InputTokens(
    /** Corner radius for text fields — matches AppShapes.extraSmall */
    val cornerRadius       : Dp           = 4.dp,
    /** Minimum height for all input fields */
    val minHeight          : Dp           = 56.dp,
)

data class ComponentTokens(
    val button : ButtonTokens = ButtonTokens(),
    val card   : CardTokens   = CardTokens(),
    val input  : InputTokens  = InputTokens(),
)

/** CompositionLocal for [ComponentTokens]. Accessed via `AppTheme.components`. */
val LocalComponentTokens = compositionLocalOf { ComponentTokens() }
