package com.themy.app.ui.tokens

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable

/**
 * AppTheme — the unified access point for the entire custom design system.
 *
 * ── USAGE ─────────────────────────────────────────────────────────────────────
 * Instead of calling LocalSpacing.current everywhere, composables call:
 *
 *   AppTheme.spacing.md        → 16.dp
 *   AppTheme.elevations.card   → 2.dp
 *   AppTheme.colors.success    → Color(0xFF2E7D32) in light mode
 *   AppTheme.components.button.cornerRadius → 100.dp
 *
 * Combined with MaterialTheme:
 *   MaterialTheme.colorScheme.primary → M3 primary role
 *   MaterialTheme.typography.bodyLarge → M3 body style
 *
 * Together, AppTheme + MaterialTheme give you a complete, zero-hardcoded-value
 * design system.
 *
 * ── RULE ─────────────────────────────────────────────────────────────────────
 * If MaterialTheme has it → use MaterialTheme.
 * If it's domain-specific (success, warning, spacing, elevation) → use AppTheme.
 * NEVER hardcode Color(...), dp, sp, or FontWeight directly in a composable.
 */
object AppTheme {

    /** Custom spacing scale (4dp base grid). */
    val spacing: Spacing
        @Composable
        @ReadOnlyComposable
        get() = LocalSpacing.current

    /** Semantic elevation tokens for consistent lift across components. */
    val elevations: Elevation
        @Composable
        @ReadOnlyComposable
        get() = LocalElevations.current

    /**
     * Semantic status colors (success, warning, info) with light/dark variants.
     * These do NOT exist in MaterialTheme — they are domain-specific extensions.
     */
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current

    /** App-level component standards (corner radius, padding, height). */
    val components: ComponentTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalComponentTokens.current
}
