package com.themy.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// ════════════════════════════════════════════════════════════════════════════════
// ThemeMode & ColorOption — shared enums used by DataStore, ViewModel, and UI
// ════════════════════════════════════════════════════════════════════════════════

/**
 * Represents the user's preferred theme mode.
 * Stored as a string key in DataStore for safe serialization.
 */
enum class ThemeMode(val key: String, val label: String) {
    LIGHT("light", "Light"),
    DARK("dark", "Dark"),
    SYSTEM("system", "System");

    companion object {
        fun fromKey(key: String) = entries.firstOrNull { it.key == key } ?: SYSTEM
    }
}

/**
 * Selectable seed colors for the custom static color palette.
 * Each option provides a pre-crafted Material3 color scheme for both light and dark.
 *
 * WHY pre-crafted schemes?
 * Programmatic M3 tonal palette derivation from a seed color requires the
 * Material Color Utilities (mcv) library or Android 12+ dynamic color APIs.
 * Pre-crafting them here keeps the teaching focus on the ARCHITECTURE, not
 * on color math — while still using fully correct M3 color role values.
 */
enum class ColorOption(val key: String, val label: String, val seed: Color) {
    PURPLE("purple", "Purple", Color(0xFF6650A4)),
    BLUE("blue", "Blue", Color(0xFF1565C0)),
    GREEN("green", "Green", Color(0xFF1B6E3C)),
    ORANGE("orange", "Orange", Color(0xFFBC4A00)),
    RED("red", "Red", Color(0xFFB3261E)),
    TEAL("teal", "Teal", Color(0xFF006A60));

    companion object {
        fun fromKey(key: String) = entries.firstOrNull { it.key == key } ?: PURPLE
    }

    /** Returns the correct [ColorScheme] for this option based on [isDark]. */
    fun getColorScheme(isDark: Boolean): ColorScheme = when (this) {
        PURPLE -> if (isDark) PurpleDark else PurpleLight
        BLUE   -> if (isDark) BlueDark   else BlueLight
        GREEN  -> if (isDark) GreenDark  else GreenLight
        ORANGE -> if (isDark) OrangeDark else OrangeLight
        RED    -> if (isDark) RedDark    else RedLight
        TEAL   -> if (isDark) TealDark   else TealLight
    }
}

// ════════════════════════════════════════════════════════════════════════════════
// PURPLE — M3 Baseline palette (official Material3 reference values)
// ════════════════════════════════════════════════════════════════════════════════

internal val PurpleLight = lightColorScheme(
    primary             = Color(0xFF6650A4),
    onPrimary           = Color(0xFFFFFFFF),
    primaryContainer    = Color(0xFFEADDFF),
    onPrimaryContainer  = Color(0xFF21005D),
    secondary           = Color(0xFF625B71),
    onSecondary         = Color(0xFFFFFFFF),
    secondaryContainer  = Color(0xFFE8DEF8),
    onSecondaryContainer= Color(0xFF1D192B),
    tertiary            = Color(0xFF7D5260),
    onTertiary          = Color(0xFFFFFFFF),
    tertiaryContainer   = Color(0xFFFFD8E4),
    onTertiaryContainer = Color(0xFF31111D),
)

internal val PurpleDark = darkColorScheme(
    primary             = Color(0xFFD0BCFF),
    onPrimary           = Color(0xFF381E72),
    primaryContainer    = Color(0xFF4F378B),
    onPrimaryContainer  = Color(0xFFEADDFF),
    secondary           = Color(0xFFCCC2DC),
    onSecondary         = Color(0xFF332D41),
    secondaryContainer  = Color(0xFF4A4458),
    onSecondaryContainer= Color(0xFFE8DEF8),
    tertiary            = Color(0xFFEFB8C8),
    onTertiary          = Color(0xFF492532),
    tertiaryContainer   = Color(0xFF633B48),
    onTertiaryContainer = Color(0xFFFFD8E4),
)

// ════════════════════════════════════════════════════════════════════════════════
// BLUE
// ════════════════════════════════════════════════════════════════════════════════

internal val BlueLight = lightColorScheme(
    primary             = Color(0xFF1565C0),
    onPrimary           = Color(0xFFFFFFFF),
    primaryContainer    = Color(0xFFD3E4FF),
    onPrimaryContainer  = Color(0xFF001945),
    secondary           = Color(0xFF506A96),
    onSecondary         = Color(0xFFFFFFFF),
    secondaryContainer  = Color(0xFFD7E3FF),
    onSecondaryContainer= Color(0xFF0B1F3D),
    tertiary            = Color(0xFF3D7A8A),
    onTertiary          = Color(0xFFFFFFFF),
    tertiaryContainer   = Color(0xFFBDE9F9),
    onTertiaryContainer = Color(0xFF001F28),
)

internal val BlueDark = darkColorScheme(
    primary             = Color(0xFFA9C7FF),
    onPrimary           = Color(0xFF002F6A),
    primaryContainer    = Color(0xFF0A4D97),
    onPrimaryContainer  = Color(0xFFD3E4FF),
    secondary           = Color(0xFFACCBFF),
    onSecondary         = Color(0xFF1E3561),
    secondaryContainer  = Color(0xFF37507A),
    onSecondaryContainer= Color(0xFFD7E3FF),
    tertiary            = Color(0xFF86D0E7),
    onTertiary          = Color(0xFF003543),
    tertiaryContainer   = Color(0xFF1D5060),
    onTertiaryContainer = Color(0xFFBDE9F9),
)

// ════════════════════════════════════════════════════════════════════════════════
// GREEN
// ════════════════════════════════════════════════════════════════════════════════

internal val GreenLight = lightColorScheme(
    primary             = Color(0xFF1B6E3C),
    onPrimary           = Color(0xFFFFFFFF),
    primaryContainer    = Color(0xFFA8F5BE),
    onPrimaryContainer  = Color(0xFF002111),
    secondary           = Color(0xFF4A7A5C),
    onSecondary         = Color(0xFFFFFFFF),
    secondaryContainer  = Color(0xFFCCF0D8),
    onSecondaryContainer= Color(0xFF072014),
    tertiary            = Color(0xFF386B69),
    onTertiary          = Color(0xFFFFFFFF),
    tertiaryContainer   = Color(0xFFBBECED),
    onTertiaryContainer = Color(0xFF00201F),
)

internal val GreenDark = darkColorScheme(
    primary             = Color(0xFF74D8A0),
    onPrimary           = Color(0xFF003920),
    primaryContainer    = Color(0xFF00542F),
    onPrimaryContainer  = Color(0xFFA8F5BE),
    secondary           = Color(0xFF90D4A6),
    onSecondary         = Color(0xFF1A3D28),
    secondaryContainer  = Color(0xFF31543D),
    onSecondaryContainer= Color(0xFFCCF0D8),
    tertiary            = Color(0xFF80D4D4),
    onTertiary          = Color(0xFF003737),
    tertiaryContainer   = Color(0xFF1E4E4E),
    onTertiaryContainer = Color(0xFFBBECED),
)

// ════════════════════════════════════════════════════════════════════════════════
// ORANGE
// ════════════════════════════════════════════════════════════════════════════════

internal val OrangeLight = lightColorScheme(
    primary             = Color(0xFFBC4A00),
    onPrimary           = Color(0xFFFFFFFF),
    primaryContainer    = Color(0xFFFFDBCC),
    onPrimaryContainer  = Color(0xFF3B0F00),
    secondary           = Color(0xFF7A4F3D),
    onSecondary         = Color(0xFFFFFFFF),
    secondaryContainer  = Color(0xFFFFD3C2),
    onSecondaryContainer= Color(0xFF2F1509),
    tertiary            = Color(0xFF696000),
    onTertiary          = Color(0xFFFFFFFF),
    tertiaryContainer   = Color(0xFFF3E650),
    onTertiaryContainer = Color(0xFF201C00),
)

internal val OrangeDark = darkColorScheme(
    primary             = Color(0xFFFFB599),
    onPrimary           = Color(0xFF661A00),
    primaryContainer    = Color(0xFF8E3300),
    onPrimaryContainer  = Color(0xFFFFDBCC),
    secondary           = Color(0xFFFFBBA7),
    onSecondary         = Color(0xFF4C2517),
    secondaryContainer  = Color(0xFF623C2C),
    onSecondaryContainer= Color(0xFFFFD3C2),
    tertiary            = Color(0xFFD5C944),
    onTertiary          = Color(0xFF363200),
    tertiaryContainer   = Color(0xFF4F4800),
    onTertiaryContainer = Color(0xFFF3E650),
)

// ════════════════════════════════════════════════════════════════════════════════
// RED
// ════════════════════════════════════════════════════════════════════════════════

internal val RedLight = lightColorScheme(
    primary             = Color(0xFFB3261E),
    onPrimary           = Color(0xFFFFFFFF),
    primaryContainer    = Color(0xFFFFDAD6),
    onPrimaryContainer  = Color(0xFF410002),
    secondary           = Color(0xFF775652),
    onSecondary         = Color(0xFFFFFFFF),
    secondaryContainer  = Color(0xFFFFDAD6),
    onSecondaryContainer= Color(0xFF2C1512),
    tertiary            = Color(0xFF715B2E),
    onTertiary          = Color(0xFFFFFFFF),
    tertiaryContainer   = Color(0xFFFDD999),
    onTertiaryContainer = Color(0xFF261A00),
)

internal val RedDark = darkColorScheme(
    primary             = Color(0xFFFFB4AB),
    onPrimary           = Color(0xFF690005),
    primaryContainer    = Color(0xFF93000A),
    onPrimaryContainer  = Color(0xFFFFDAD6),
    secondary           = Color(0xFFE7BDB8),
    onSecondary         = Color(0xFF442924),
    secondaryContainer  = Color(0xFF5D3F3B),
    onSecondaryContainer= Color(0xFFFFDAD6),
    tertiary            = Color(0xFFE0C46C),
    onTertiary          = Color(0xFF3D2F00),
    tertiaryContainer   = Color(0xFF574600),
    onTertiaryContainer = Color(0xFFFDD999),
)

// ════════════════════════════════════════════════════════════════════════════════
// TEAL
// ════════════════════════════════════════════════════════════════════════════════

internal val TealLight = lightColorScheme(
    primary             = Color(0xFF006A60),
    onPrimary           = Color(0xFFFFFFFF),
    primaryContainer    = Color(0xFF9EF2E4),
    onPrimaryContainer  = Color(0xFF00201C),
    secondary           = Color(0xFF4A6361),
    onSecondary         = Color(0xFFFFFFFF),
    secondaryContainer  = Color(0xFFCCE8E5),
    onSecondaryContainer= Color(0xFF051F1E),
    tertiary            = Color(0xFF476278),
    onTertiary          = Color(0xFFFFFFFF),
    tertiaryContainer   = Color(0xFFCAE6FF),
    onTertiaryContainer = Color(0xFF001E2E),
)

internal val TealDark = darkColorScheme(
    primary             = Color(0xFF45D4C8),
    onPrimary           = Color(0xFF003732),
    primaryContainer    = Color(0xFF005046),
    onPrimaryContainer  = Color(0xFF9EF2E4),
    secondary           = Color(0xFF97CCCA),
    onSecondary         = Color(0xFF1D3635),
    secondaryContainer  = Color(0xFF324E4C),
    onSecondaryContainer= Color(0xFFCCE8E5),
    tertiary            = Color(0xFF8ACFEC),
    onTertiary          = Color(0xFF08354C),
    tertiaryContainer   = Color(0xFF2B4D63),
    onTertiaryContainer = Color(0xFFCAE6FF),
)
