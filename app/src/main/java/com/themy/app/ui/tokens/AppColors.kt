package com.themy.app.ui.tokens

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * AppColors — semantic colors that Material3 does NOT provide.
 *
 * ── WHY THESE COLORS AREN'T IN MaterialTheme ─────────────────────────────────
 * Material3's colorScheme covers UI structure roles:
 *   primary, secondary, tertiary, surface, background, error, outline…
 *
 * But it deliberately omits SEMANTIC STATUS colors like success, warning, info —
 * because these are domain-specific. A banking app's "success" is different
 * from a weather app's "success". Material leaves this to you.
 *
 * Common mistake: Color(0xFF00FF00) for success — hardcoded, ignores dark mode,
 * impossible to maintain. Correct: AppTheme.colors.success here, mapped to a
 * proper light/dark contrast pair.
 *
 * ── FULL COLOR PAIR SYSTEM ───────────────────────────────────────────────────
 * Following M3's own convention, each semantic color has:
 *   - color          → The background/fill color
 *   - onColor        → Text/icon color drawn ON TOP of [color] (must contrast 4.5:1)
 *   - colorContainer → A softer tinted container for chips, badges, banners
 *   - onColorContainer → Text/icon on top of the container
 *
 * This mirrors how M3 defines primary/onPrimary/primaryContainer/onPrimaryContainer.
 */
data class AppColors(
    // ── Success ───────────────────────────────────────────────────────────────
    val success            : Color,
    val onSuccess          : Color,
    val successContainer   : Color,
    val onSuccessContainer : Color,
    // ── Warning ───────────────────────────────────────────────────────────────
    val warning            : Color,
    val onWarning          : Color,
    val warningContainer   : Color,
    val onWarningContainer : Color,
    // ── Info ──────────────────────────────────────────────────────────────────
    val info               : Color,
    val onInfo             : Color,
    val infoContainer      : Color,
    val onInfoContainer    : Color,
)

/**
 * Light-mode semantic color values.
 * Colors are chosen to pass WCAG AA contrast ratio (≥ 4.5:1) against their
 * "on" counterpart.
 */
val LightAppColors = AppColors(
    success             = Color(0xFF2E7D32),
    onSuccess           = Color(0xFFFFFFFF),
    successContainer    = Color(0xFFB8F0B9),
    onSuccessContainer  = Color(0xFF002204),

    warning             = Color(0xFFB45309),
    onWarning           = Color(0xFFFFFFFF),
    warningContainer    = Color(0xFFFFE0B2),
    onWarningContainer  = Color(0xFF3A1A00),

    info                = Color(0xFF1565C0),
    onInfo              = Color(0xFFFFFFFF),
    infoContainer       = Color(0xFFBBDEFB),
    onInfoContainer     = Color(0xFF001D3D),
)

/**
 * Dark-mode semantic color values.
 * Swapped so the "color" is lighter (suitable for dark surfaces) and
 * the container is a richer dark tint.
 */
val DarkAppColors = AppColors(
    success             = Color(0xFF86E886),
    onSuccess           = Color(0xFF003A0A),
    successContainer    = Color(0xFF1B5C1F),
    onSuccessContainer  = Color(0xFFB8F0B9),

    warning             = Color(0xFFFFC84A),
    onWarning           = Color(0xFF4A2800),
    warningContainer    = Color(0xFF6B3900),
    onWarningContainer  = Color(0xFFFFDDB3),

    info                = Color(0xFF90CAF9),
    onInfo              = Color(0xFF003063),
    infoContainer       = Color(0xFF004A95),
    onInfoContainer     = Color(0xFFBBDEFB),
)

/** CompositionLocal for [AppColors]. Accessed via `AppTheme.colors`. */
val LocalAppColors = compositionLocalOf<AppColors> { LightAppColors }
