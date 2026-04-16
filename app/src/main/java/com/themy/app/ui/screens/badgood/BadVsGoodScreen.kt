package com.themy.app.ui.screens.badgood

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.themy.app.ui.tokens.AppTheme

/**
 * BadVsGoodScreen — the most educational screen in the app.
 *
 * Shows SIDE-BY-SIDE comparisons of:
 *   1. Hardcoded colors vs colorScheme
 *   2. Raw dp values vs spacing tokens
 *   3. Hardcoded TextStyle vs typography system
 *   4. Missing semantic colors vs AppTheme.colors
 *   5. Hardcoded component dimensions vs ComponentTokens
 *
 * Each comparison explains WHY the bad approach fails at scale.
 * The visual output is identical by design — the lesson is in the CODE.
 */
@Composable
fun BadVsGoodScreen() {
    val spacing = AppTheme.spacing

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.md, vertical = spacing.lg),
        verticalArrangement = Arrangement.spacedBy(spacing.lg)
    ) {
        // ── Header ─────────────────────────────────────────────────────────────
        Text(
            text  = "Bad vs Good",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text  = "The output looks identical — the difference is in maintainability, scalability, and dark-mode correctness.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        // ── 1. Colors ──────────────────────────────────────────────────────────
        ComparisonBlock(
            title       = "1. Primary Color",
            badCode     = """// ❌ HARDCODED
color = Color(0xFF6650A4)
// Problems:
// • Dark mode → invisible or low contrast
// • User's palette → ignored
// • Design change → grep 50 files""",
            goodCode    = """// ✅ THEME TOKEN
color = MaterialTheme.colorScheme.primary
// Benefits:
// • Auto light/dark adaptation
// • Respects user palette
// • 1-line to change brand color""",
            badContent  = { BadColorDemo() },
            goodContent = { GoodColorDemo() },
            explanation = "Color.primary auto-adapts. Color(0xFF...) never does.",
        )

        // ── 2. Spacing ─────────────────────────────────────────────────────────
        ComparisonBlock(
            title       = "2. Spacing / Padding",
            badCode     = """// ❌ MAGIC NUMBER
modifier = Modifier.padding(16.dp)
// Problems:
// • No semantic meaning — what is 16dp?
// • padding(12.dp) somewhere else = inconsistency
// • Can't increase app-wide padding in 1 edit""",
            goodCode    = """// ✅ SPACING TOKEN
modifier = Modifier.padding(AppTheme.spacing.md)
// Benefits:
// • Self-documenting: "medium spacing"
// • Change md = 16.dp → 20.dp everywhere at once
// • Enforces the 4dp baseline grid""",
            badContent  = { BadSpacingDemo() },
            goodContent = { GoodSpacingDemo() },
            explanation = "AppTheme.spacing.md = 16.dp today. Change it once, applies everywhere.",
        )

        // ── 3. Typography ──────────────────────────────────────────────────────
        ComparisonBlock(
            title       = "3. Text Style",
            badCode     = """// ❌ HARDCODED STYLE
Text(
  text = "Hello",
  fontSize   = 16.sp,
  fontWeight = FontWeight.Bold,
  fontFamily = FontFamily.Default
)
// Problems:
// • Brand font never applied
// • Cannot change globally
// • No semantic meaning""",
            goodCode    = """// ✅ TYPOGRAPHY TOKEN
Text(
  text  = "Hello",
  style = MaterialTheme.typography.bodyLarge,
  // color from colorScheme automatically
)
// Benefits:
// • Brand font (Outfit) applied automatically
// • Size/weight/spacing from type scale
// • Change font in Type.kt → updates everywhere""",
            badContent  = { BadTypographyDemo() },
            goodContent = { GoodTypographyDemo() },
            explanation = "typography.bodyLarge carries font, size, weight, spacing — all from one source.",
        )

        // ── 4. Semantic Colors ─────────────────────────────────────────────────
        ComparisonBlock(
            title       = "4. Semantic Status Colors",
            badCode     = """// ❌ HARDCODED SEMANTIC COLOR
Surface(color = Color(0xFF00C853)) { // "green = success"
  Text("Payment successful", color = Color.White)
}
// Problems:
// • No dark mode pair
// • Contrast not guaranteed
// • Not reusable""",
            goodCode    = """// ✅ CUSTOM TOKEN
Surface(color = AppTheme.colors.successContainer) {
  Text(
    "Payment successful",
    color = AppTheme.colors.onSuccessContainer
  )
}
// Benefits:
// • Light/dark variants defined in AppColors.kt
// • WCAG AA contrast guaranteed
// • Rename "success" once to update everywhere""",
            badContent  = { BadSemanticColorDemo() },
            goodContent = { GoodSemanticColorDemo() },
            explanation = "AppTheme.colors.success has a proper dark variant. Color(green) does not.",
        )

        // ── 5. Component Dimensions ────────────────────────────────────────────
        ComparisonBlock(
            title       = "5. Component Dimensions",
            badCode     = """// ❌ INLINE MAGIC NUMBERS
Button(
  modifier = Modifier
    .height(48.dp)
    .padding(horizontal = 24.dp),
  shape = RoundedCornerShape(100.dp),
) { ... }
// Problems:
// • Repeated in every button call site
// • Change one → must update 20 places""",
            goodCode    = """// ✅ COMPONENT TOKEN
val btn = AppTheme.components.button
Button(
  modifier = Modifier
    .height(btn.minHeight)
    .padding(horizontal = btn.horizontalPadding),
  shape = RoundedCornerShape(btn.cornerRadius),
) { ... }
// Benefits:
// • One source of truth for button dimensions
// • Design update = 1 file change""",
            badContent  = { BadComponentDemo() },
            goodContent = { GoodComponentDemo() },
            explanation = "ComponentTokens centralise all button standards. No scattered 48.dp references.",
        )

        Spacer(Modifier.height(AppTheme.spacing.sm))
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// ComparisonBlock layout
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun ComparisonBlock(
    title      : String,
    badCode    : String,
    goodCode   : String,
    badContent : @Composable () -> Unit,
    goodContent: @Composable () -> Unit,
    explanation: String,
) {
    val spacing = AppTheme.spacing
    ElevatedCard(
        modifier  = Modifier.fillMaxWidth(),
        shape     = MaterialTheme.shapes.medium,
        elevation = CardDefaults.elevatedCardElevation(AppTheme.elevations.card),
        colors    = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(
            modifier = Modifier.padding(spacing.md),
            verticalArrangement = Arrangement.spacedBy(spacing.sm),
        ) {
            // Title
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Side-by-side visual
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing.xs),
            ) {
                DemoPanel(
                    label   = "❌ Bad",
                    labelColor = AppTheme.colors.warning,
                    modifier = Modifier.weight(1f),
                    content  = badContent,
                )
                DemoPanel(
                    label   = "✅ Good",
                    labelColor = AppTheme.colors.success,
                    modifier = Modifier.weight(1f),
                    content  = goodContent,
                )
            }

            // Code comparison
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing.xs),
            ) {
                CodeBlock(
                    code     = badCode,
                    modifier = Modifier.weight(1f),
                    isBad    = true,
                )
                CodeBlock(
                    code     = goodCode,
                    modifier = Modifier.weight(1f),
                    isBad    = false,
                )
            }

            // Explanation
            Surface(
                color    = MaterialTheme.colorScheme.primaryContainer,
                shape    = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier  = Modifier.padding(spacing.xs),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(spacing.xxs),
                ) {
                    Icon(
                        imageVector       = Icons.Filled.Check,
                        contentDescription= null,
                        tint              = MaterialTheme.colorScheme.primary,
                        modifier          = Modifier.size(16.dp),
                    )
                    Text(
                        text  = explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
            }
        }
    }
}

@Composable
private fun DemoPanel(
    label     : String,
    labelColor: Color,
    modifier  : Modifier,
    content   : @Composable () -> Unit,
) {
    Column(
        modifier            = modifier,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xxs),
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = labelColor)
        Box(
            modifier          = Modifier
                .fillMaxWidth()
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, MaterialTheme.shapes.small)
                .background(MaterialTheme.colorScheme.surface, MaterialTheme.shapes.small)
                .padding(AppTheme.spacing.xs),
            contentAlignment  = Alignment.Center,
        ) {
            content()
        }
    }
}

@Composable
private fun CodeBlock(code: String, modifier: Modifier, isBad: Boolean) {
    val bg = if (isBad)
        AppTheme.colors.warningContainer.copy(alpha = 0.3f)
    else
        AppTheme.colors.successContainer.copy(alpha = 0.3f)

    Box(
        modifier = modifier
            .background(bg, MaterialTheme.shapes.small)
            .padding(AppTheme.spacing.xs)
    ) {
        Text(
            text  = code,
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = FontFamily.Monospace,
                fontSize   = 9.sp,
                lineHeight = 13.sp,
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Demo composables — BAD (intentionally hardcoded for demonstration only)
// ─────────────────────────────────────────────────────────────────────────────

/** BAD: hardcoded color. Breaks dark mode and ignores user palette. */
@Composable
private fun BadColorDemo() {
    @Suppress("MagicNumber")
    Surface(
        color    = Color(0xFF6650A4), // ← HARDCODED. Don't do this.
        shape    = MaterialTheme.shapes.small,
    ) {
        Text(
            text     = "Primary",
            color    = Color.White,  // ← HARDCODED
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style    = MaterialTheme.typography.labelMedium,
        )
    }
}

/** GOOD: colorScheme adapts to light/dark and palette selection. */
@Composable
private fun GoodColorDemo() {
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = MaterialTheme.shapes.small,
    ) {
        Text(
            text     = "Primary",
            color    = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(
                horizontal = AppTheme.spacing.sm,
                vertical   = AppTheme.spacing.xxs,
            ),
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

/** BAD: magic number padding — 16.dp with no semantic meaning. */
@Composable
private fun BadSpacingDemo() {
    @Suppress("MagicNumber")
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.small,
    ) {
        Text(
            text     = "Padded",
            modifier = Modifier.padding(16.dp), // ← Magic number
            style    = MaterialTheme.typography.labelMedium,
            color    = MaterialTheme.colorScheme.onSecondaryContainer,
        )
    }
}

/** GOOD: named spacing token with semantic meaning. */
@Composable
private fun GoodSpacingDemo() {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.small,
    ) {
        Text(
            text     = "Padded",
            modifier = Modifier.padding(AppTheme.spacing.md), // ← Token
            style    = MaterialTheme.typography.labelMedium,
            color    = MaterialTheme.colorScheme.onSecondaryContainer,
        )
    }
}

/** BAD: raw TextStyle — no brand font, no semantic role. */
@Composable
private fun BadTypographyDemo() {
    @Suppress("MagicNumber")
    Text(
        text       = "Hello World",
        fontSize   = 14.sp,             // ← Hardcoded
        fontWeight = FontWeight.Bold,   // ← Hardcoded
        fontFamily = FontFamily.Default, // ← Hardcoded → no brand font
        color      = MaterialTheme.colorScheme.onSurface,
    )
}

/** GOOD: typography token carries font, size, weight from Type.kt. */
@Composable
private fun GoodTypographyDemo() {
    Text(
        text  = "Hello World",
        style = MaterialTheme.typography.titleSmall, // ← Brand font, correct scale
        color = MaterialTheme.colorScheme.onSurface,
    )
}

/** BAD: hardcoded green color for success — no dark mode, poor contrast. */
@Composable
private fun BadSemanticColorDemo() {
    @Suppress("MagicNumber")
    Surface(
        color = Color(0xFF00C853), // ← HARDCODED green
        shape = MaterialTheme.shapes.small,
    ) {
        Text(
            text     = "Success",
            color    = Color.White, // ← Might fail contrast check
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style    = MaterialTheme.typography.labelSmall,
        )
    }
}

/** GOOD: AppColors.successContainer with guaranteed contrast pair. */
@Composable
private fun GoodSemanticColorDemo() {
    Surface(
        color = AppTheme.colors.successContainer,
        shape = MaterialTheme.shapes.small,
    ) {
        Text(
            text     = "Success",
            color    = AppTheme.colors.onSuccessContainer,
            modifier = Modifier.padding(
                horizontal = AppTheme.spacing.sm,
                vertical   = AppTheme.spacing.xxs,
            ),
            style = MaterialTheme.typography.labelSmall,
        )
    }
}

/** BAD: inline magic number component dimensions. */
@Composable
private fun BadComponentDemo() {
    @Suppress("MagicNumber")
    Button(
        onClick  = {},
        modifier = Modifier
            .height(48.dp)           // ← Magic number
            .padding(horizontal = 0.dp),
    ) {
        Text("Action", style = MaterialTheme.typography.labelLarge)
    }
}

/** GOOD: ComponentTokens centralise dimensions. */
@Composable
private fun GoodComponentDemo() {
    val btn = AppTheme.components.button
    Button(
        onClick  = {},
        modifier = Modifier.height(btn.minHeight), // ← Token
    ) {
        Text("Action", style = MaterialTheme.typography.labelLarge)
    }
}
