package com.themy.app.ui.theme

import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.themy.app.ui.tokens.AppColors
import com.themy.app.ui.tokens.ComponentTokens
import com.themy.app.ui.tokens.DarkAppColors
import com.themy.app.ui.tokens.Elevation
import com.themy.app.ui.tokens.LightAppColors
import com.themy.app.ui.tokens.LocalAppColors
import com.themy.app.ui.tokens.LocalComponentTokens
import com.themy.app.ui.tokens.LocalElevations
import com.themy.app.ui.tokens.LocalSpacing
import com.themy.app.ui.tokens.Spacing

/**
 * ThemyTheme — the single source of truth for the entire design system.
 *
 * ── HOW IT WORKS ─────────────────────────────────────────────────────────────
 * 1. Decides light/dark based on [themeMode] (or system default).
 * 2. Selects a [ColorScheme]:
 *    • If [isDynamicColor] is ON and API >= S → wallpaper-based dynamic scheme.
 *      → The palette selector is irrelevant and ignored in this branch.
 *    • If [isDynamicColor] is OFF → use the pre-crafted scheme for [colorOption].
 * 3. Animates every color role transition (600 ms tween) so theme changes feel
 *    smooth rather than jarring instant flips.
 * 4. Provides the full custom token layer (Spacing, Elevation, AppColors,
 *    ComponentTokens) via CompositionLocal so any composable in the tree can
 *    access them via AppTheme.spacing, AppTheme.colors, etc.
 * 5. Wraps everything in MaterialTheme with our custom Typography and Shapes.
 *
 * ── WHY MaterialTheme? ───────────────────────────────────────────────────────
 * MaterialTheme is a CompositionLocal bundle. Every Material3 component reads
 * its colors, typography, and shapes from it automatically. By wrapping our
 * content in MaterialTheme we get consistent theming across ALL components
 * without passing props down manually — that's the power of the composition
 * local pattern.
 *
 * ── M2 vs M3 ─────────────────────────────────────────────────────────────────
 * M2 used `colors = Colors(primary=..., surface=...)` — a flat list.
 * M3 uses `colorScheme = ColorScheme(...)` — a semantic role system.
 *
 * In M3 you never say "make this primary-blue". You say "this is a primary
 * surface" and the scheme decides the exact color. This is why we set
 * colorScheme once here and never touch Color directly in UI code.
 */
@Composable
fun ThemyTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    colorOption: ColorOption = ColorOption.PURPLE,
    isDynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current

    // ── Step 1: resolve dark/light ────────────────────────────────────────────
    val isDark = when (themeMode) {
        ThemeMode.LIGHT  -> false
        ThemeMode.DARK   -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    // ── Step 2: select color scheme ───────────────────────────────────────────
    val targetColorScheme: ColorScheme = when {
        isDynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            // Material You: colors adapts to the user's wallpaper.
            // Palette selection is totally ignored in this branch (by design).
            if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        else -> colorOption.getColorScheme(isDark)
    }

    // ── Step 3: animate every color role for smooth transitions ───────────────
    val animatedScheme = targetColorScheme.animate()

    // ── Step 4: pick the custom token instances that match light/dark ─────────
    val appColors = remember(isDark) { if (isDark) DarkAppColors else LightAppColors }

    // ── Step 5: provide everything via CompositionLocal ───────────────────────
    CompositionLocalProvider(
        LocalSpacing        provides Spacing(),
        LocalElevations     provides Elevation(),
        LocalAppColors      provides appColors,
        LocalComponentTokens provides ComponentTokens(),
    ) {
        MaterialTheme(
            colorScheme = animatedScheme,
            typography  = AppTypography,
            shapes      = AppShapes,
            content     = content
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Color animation helper
// ─────────────────────────────────────────────────────────────────────────────

/**
 * Animates every color role in a [ColorScheme] so that switching themes
 * produces a smooth cross-fade rather than an abrupt snap.
 *
 * Each color is individually animated with [animateColorAsState] using a
 * 600ms tween. Because ColorScheme is immutable, we rebuild a copy with
 * the animated values on every frame during the transition.
 */
@Composable
private fun ColorScheme.animate(): ColorScheme {
    @Composable fun Color.anim() = animateColorAsState(this, tween(600), label = "color").value
    return this.copy(
        primary                = primary.anim(),
        onPrimary              = onPrimary.anim(),
        primaryContainer       = primaryContainer.anim(),
        onPrimaryContainer     = onPrimaryContainer.anim(),
        secondary              = secondary.anim(),
        onSecondary            = onSecondary.anim(),
        secondaryContainer     = secondaryContainer.anim(),
        onSecondaryContainer   = onSecondaryContainer.anim(),
        tertiary               = tertiary.anim(),
        onTertiary             = onTertiary.anim(),
        tertiaryContainer      = tertiaryContainer.anim(),
        onTertiaryContainer    = onTertiaryContainer.anim(),
        background             = background.anim(),
        onBackground           = onBackground.anim(),
        surface                = surface.anim(),
        onSurface              = onSurface.anim(),
        surfaceVariant         = surfaceVariant.anim(),
        onSurfaceVariant       = onSurfaceVariant.anim(),
        surfaceTint            = surfaceTint.anim(),
        inverseSurface         = inverseSurface.anim(),
        inverseOnSurface       = inverseOnSurface.anim(),
        inversePrimary         = inversePrimary.anim(),
        error                  = error.anim(),
        onError                = onError.anim(),
        errorContainer         = errorContainer.anim(),
        onErrorContainer       = onErrorContainer.anim(),
        outline                = outline.anim(),
        outlineVariant         = outlineVariant.anim(),
        scrim                  = scrim.anim(),
        surfaceBright          = surfaceBright.anim(),
        surfaceDim             = surfaceDim.anim(),
        surfaceContainer       = surfaceContainer.anim(),
        surfaceContainerHigh   = surfaceContainerHigh.anim(),
        surfaceContainerHighest= surfaceContainerHighest.anim(),
        surfaceContainerLow    = surfaceContainerLow.anim(),
        surfaceContainerLowest = surfaceContainerLowest.anim(),
    )
}
