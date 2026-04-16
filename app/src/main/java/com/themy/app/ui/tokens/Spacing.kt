package com.themy.app.ui.tokens

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Spacing — custom layout spacing tokens.
 *
 * ── WHY A SPACING SYSTEM? ────────────────────────────────────────────────────
 * Without a system, developers pick arbitrary dp values: 12.dp, 15.dp, 18.dp.
 * This creates visual inconsistency and makes global spacing changes painful
 * (grep-and-replace across hundreds of files).
 *
 * With a spacing system:
 *   - All spacing comes from a named semantic token (md = 16.dp).
 *   - To change the app-wide padding, update ONE value here.
 *   - Designers and developers share a common vocabulary.
 *
 * ── TOKEN SCALE ──────────────────────────────────────────────────────────────
 * Follows a base-4 scale (4, 8, 12, 16, 24, 32, 48, 64) which aligns with
 * Material Design's 4dp baseline grid.
 */
data class Spacing(
    val none  : Dp = 0.dp,
    val xxxs  : Dp = 2.dp,
    val xxs   : Dp = 4.dp,
    val xs    : Dp = 8.dp,
    val sm    : Dp = 12.dp,
    val md    : Dp = 16.dp,   // ← Standard screen padding
    val lg    : Dp = 24.dp,   // ← Card internal padding, section spacing
    val xl    : Dp = 32.dp,
    val xxl   : Dp = 48.dp,
    val xxxl  : Dp = 64.dp,
)

/**
 * CompositionLocal for [Spacing].
 *
 * Accessed via `AppTheme.spacing` — see AppTheme.kt.
 * Using compositionLocalOf (not staticCompositionLocalOf) means any composable
 * reading it will recompose if the Spacing instance changes.
 */
val LocalSpacing = compositionLocalOf { Spacing() }
