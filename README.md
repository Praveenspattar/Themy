# Themy 🎨

A production-quality Android app built with **Kotlin + Jetpack Compose** that teaches **Material Design 3 (Material You)** theming in depth. Every pixel is driven by a design token — no hardcoded values anywhere.

---

## Project Structure

```
ui/
├── theme/
│   ├── Color.kt       ← 6 pre-crafted ColorScheme pairs (light + dark)
│   ├── Type.kt        ← All 15 M3 type roles (Outfit via Google Fonts)
│   ├── Shape.kt       ← Shape scale ExtraSmall → ExtraLarge
│   └── Theme.kt       ← ThemyTheme composable + animated color transitions
│
├── tokens/            ← Custom design system layer (extends MaterialTheme)
│   ├── Spacing.kt     ← Base-4 spacing scale (xxs=4 … xxxl=64)
│   ├── Elevation.kt   ← Semantic elevation tokens (card, dialog, fab…)
│   ├── AppColors.kt   ← Success/Warning/Info with light + dark variants
│   ├── ComponentTokens.kt ← Button, Card, Input dimension standards
│   └── AppTheme.kt    ← Unified access: AppTheme.spacing / .colors / etc.
│
├── viewmodel/
│   └── ThemeViewModel.kt  ← StateFlow state holder, MVVM
│
├── navigation/
│   └── AppNavigation.kt   ← NavHost + NavigationBar (5 screens)
│
└── screens/
    ├── home/            ← Overview + token quick reference
    ├── settings/        ← Theme mode, dynamic color, color palette
    ├── components/      ← All M3 components + semantic color demo
    ├── typography/      ← All 15 type roles with visual samples
    └── badgood/         ← Side-by-side bad vs good pattern comparisons
```

---

## Theme Architecture

### Layer 1 — Material3 (`MaterialTheme`)

The foundation. Accessed via `MaterialTheme.colorScheme.*`, `MaterialTheme.typography.*`, `MaterialTheme.shapes.*`.

| Token namespace | What it contains |
|---|---|
| `colorScheme` | 30 semantic color roles (primary, surface, error…) |
| `typography` | 15 type styles (displayLarge → labelSmall) |
| `shapes` | 5 shape tiers (extraSmall → extraLarge) |

### Layer 2 — Custom Tokens (`AppTheme`)

Domain-specific extensions that M3 doesn't provide. Delivered via `CompositionLocal`.

| Token namespace | What it contains |
|---|---|
| `AppTheme.spacing` | Base-4 dp scale: xxs=4, xs=8, sm=12, md=16, lg=24… |
| `AppTheme.elevations` | Named elevations: card=2dp, dialog=6dp, fab=8dp |
| `AppTheme.colors` | Success, Warning, Info with on/container pairs |
| `AppTheme.components` | Button, Card, Input dimension standards |

### The Rule
> If `MaterialTheme` has it → use `MaterialTheme`.  
> If it's domain-specific → use `AppTheme`.  
> Never hardcode `Color(...)`, `dp`, `sp`, or `FontWeight` directly.

---

## How Dynamic Theming Works

```
ThemyTheme(themeMode, colorOption, isDynamicColor)
    │
    ├── isDynamicColor = true AND API >= 31 (Android 12+)
    │       └── dynamicLightColorScheme(context) / dynamicDarkColorScheme(context)
    │           → Colors derived from user's wallpaper
    │           → colorOption is IGNORED (palette is irrelevant)
    │
    └── isDynamicColor = false  OR  API < 31
            └── colorOption.getColorScheme(isDark)
                → Pre-crafted palette (Purple / Blue / Green / Orange / Red / Teal)
                → User selects their preferred seed color

Every color role is animated with animateColorAsState(tween(600ms))
→ Silky smooth theme transitions, no activity restart needed.
```

### Persistence
Preferences are stored in **DataStore** (typed key-value, replaces SharedPreferences):
- `theme_mode` → "light" / "dark" / "system"
- `color_option` → "purple" / "blue" / "green" / "orange" / "red" / "teal"
- `is_dynamic_color` → `true` / `false`

---

## How to Extend the Theme

### Add a new spacing value
```kotlin
// Spacing.kt
data class Spacing(
    ...
    val xxxxl: Dp = 96.dp,  // ← add here
)
// Usage immediately: AppTheme.spacing.xxxxl
```

### Add a new semantic color
```kotlin
// AppColors.kt
data class AppColors(
    ...
    val neutral: Color,
    val onNeutral: Color,
)
val LightAppColors = AppColors(..., neutral = Color(0xFF757575), ...)
val DarkAppColors  = AppColors(..., neutral = Color(0xFFBDBDBD), ...)
```

### Add a new color palette option
```kotlin
// Color.kt — add to enum
PINK("pink", "Pink", Color(0xFFE91E63));

// Color.kt — add schemes
internal val PinkLight = lightColorScheme(primary = Color(0xFFE91E63), ...)
internal val PinkDark  = darkColorScheme(primary = Color(0xFFFFB3C6), ...)

// Add to getColorScheme()
PINK -> if (isDark) PinkDark else PinkLight
```

---

## Key Concepts Demonstrated

| Concept | File |
|---|---|
| M3 ColorScheme roles | `Color.kt`, `ComponentsShowcaseScreen.kt` |
| M3 vs M2 typography | `Type.kt`, `TypographyShowcaseScreen.kt` |
| Dynamic color (Material You) | `Theme.kt`, `ThemeSettingsScreen.kt` |
| CompositionLocal pattern | `AppTheme.kt`, `Spacing.kt`, `Elevation.kt` |
| DataStore persistence | `ThemePreferencesRepository.kt` |
| MVVM architecture | `ThemeViewModel.kt` |
| Animated theme transitions | `Theme.kt` (`animate()` extension) |
| Semantic status colors | `AppColors.kt`, `ComponentsShowcaseScreen.kt` |
| Component token system | `ComponentTokens.kt` |
| Bad vs Good patterns | `BadVsGoodScreen.kt` |

---

## Tech Stack

- **Language**: Kotlin 2.0.21
- **UI**: Jetpack Compose (BOM 2024.12.01)
- **Theme**: Material3
- **Font**: Outfit via Google Fonts for Compose
- **Architecture**: MVVM
- **State**: StateFlow + collectAsState
- **Persistence**: DataStore Preferences
- **Navigation**: Navigation Compose
- **minSdk**: 29 (Android 10)
