package com.themy.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.themy.app.R

/**
 * Typography system using Google Fonts (Outfit).
 *
 * ── WHY A CUSTOM TYPOGRAPHY? ──────────────────────────────────────────────────
 * M3 default typography uses Roboto. Defining a custom typography lets every
 * text element in the app pick up the brand font automatically — no per-widget
 * fontFamily arguments needed. Change the font here and it propagates everywhere.
 *
 * ── MATERIAL3 vs MATERIAL2 TYPOGRAPHY ────────────────────────────────────────
 * M2 had: h1–h6, subtitle1/2, body1/2, caption, button, overline (13 styles)
 * M3 has: display, headline, title, body, label × Large/Medium/Small (15 styles)
 *
 * The naming change reflects semantic role, not visual size alone:
 *   - displayLarge  → Hero text, marketing headlines
 *   - headlineMedium → Screen titles, section headers
 *   - titleLarge    → AppBar title, dialog title
 *   - bodyLarge     → Main readable content
 *   - labelSmall    → Captions, tags, metadata
 *
 * ── GOOGLE FONTS PROVIDER ────────────────────────────────────────────────────
 * Fonts are downloaded from Google Fonts at runtime via the GMS FontsProvider.
 * The certificate array validates the provider is authentic (prevents MITM).
 * On first launch with no internet, Compose falls back to the system default.
 */

private val googleFontProvider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage   = "com.google.android.gms",
    certificates      = R.array.com_google_android_gms_fonts_certs
)

private val OutfitFont = GoogleFont("Outfit")

private val OutfitFontFamily = FontFamily(
    Font(googleFont = OutfitFont, fontProvider = googleFontProvider, weight = FontWeight.Light),
    Font(googleFont = OutfitFont, fontProvider = googleFontProvider, weight = FontWeight.Normal),
    Font(googleFont = OutfitFont, fontProvider = googleFontProvider, weight = FontWeight.Medium),
    Font(googleFont = OutfitFont, fontProvider = googleFontProvider, weight = FontWeight.SemiBold),
    Font(googleFont = OutfitFont, fontProvider = googleFontProvider, weight = FontWeight.Bold),
)

/**
 * The complete M3 typography scale for the app.
 *
 * All 15 roles are defined explicitly — no role should fall back to Roboto.
 * letterSpacing values follow the M3 type scale specification.
 */
val AppTypography = Typography(
    // ── Display ── (large, expressive text — hero banners, splash screens)
    displayLarge = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Normal,
        fontSize     = 57.sp,
        lineHeight   = 64.sp,
        letterSpacing= (-0.25).sp,
    ),
    displayMedium = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Normal,
        fontSize     = 45.sp,
        lineHeight   = 52.sp,
        letterSpacing= 0.sp,
    ),
    displaySmall = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Normal,
        fontSize     = 36.sp,
        lineHeight   = 44.sp,
        letterSpacing= 0.sp,
    ),

    // ── Headline ── (screen-level titles, primary hierarchy)
    headlineLarge = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.SemiBold,
        fontSize     = 32.sp,
        lineHeight   = 40.sp,
        letterSpacing= 0.sp,
    ),
    headlineMedium = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.SemiBold,
        fontSize     = 28.sp,
        lineHeight   = 36.sp,
        letterSpacing= 0.sp,
    ),
    headlineSmall = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.SemiBold,
        fontSize     = 24.sp,
        lineHeight   = 32.sp,
        letterSpacing= 0.sp,
    ),

    // ── Title ── (component-level titles: AppBar, cards, dialogs)
    titleLarge = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Medium,
        fontSize     = 22.sp,
        lineHeight   = 28.sp,
        letterSpacing= 0.sp,
    ),
    titleMedium = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Medium,
        fontSize     = 16.sp,
        lineHeight   = 24.sp,
        letterSpacing= 0.15.sp,
    ),
    titleSmall = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Medium,
        fontSize     = 14.sp,
        lineHeight   = 20.sp,
        letterSpacing= 0.1.sp,
    ),

    // ── Body ── (main content, descriptions, paragraphs)
    bodyLarge = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Normal,
        fontSize     = 16.sp,
        lineHeight   = 24.sp,
        letterSpacing= 0.5.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Normal,
        fontSize     = 14.sp,
        lineHeight   = 20.sp,
        letterSpacing= 0.25.sp,
    ),
    bodySmall = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Normal,
        fontSize     = 12.sp,
        lineHeight   = 16.sp,
        letterSpacing= 0.4.sp,
    ),

    // ── Label ── (buttons, chips, tabs, captions)
    labelLarge = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Medium,
        fontSize     = 14.sp,
        lineHeight   = 20.sp,
        letterSpacing= 0.1.sp,
    ),
    labelMedium = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Medium,
        fontSize     = 12.sp,
        lineHeight   = 16.sp,
        letterSpacing= 0.5.sp,
    ),
    labelSmall = TextStyle(
        fontFamily   = OutfitFontFamily,
        fontWeight   = FontWeight.Medium,
        fontSize     = 11.sp,
        lineHeight   = 16.sp,
        letterSpacing= 0.5.sp,
    ),
)
