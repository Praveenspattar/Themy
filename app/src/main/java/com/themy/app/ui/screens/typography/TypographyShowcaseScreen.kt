package com.themy.app.ui.screens.typography

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import com.themy.app.ui.tokens.AppTheme

/**
 * TypographyShowcaseScreen.
 *
 * Displays all 15 Material3 type roles with their token name, visual sample,
 * font size, and intended usage context.
 *
 * RULE: Every Text here uses MaterialTheme.typography.* — never a hardcoded TextStyle.
 */
@Composable
fun TypographyShowcaseScreen() {
    val spacing  = AppTheme.spacing
    val typo     = MaterialTheme.typography

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.md, vertical = spacing.lg),
        verticalArrangement = Arrangement.spacedBy(spacing.xs),
    ) {
        Text(
            text  = "Typography",
            style = typo.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text  = "All 15 M3 type roles — using Outfit font. Every style is defined in Type.kt.",
            style = typo.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = spacing.sm),
            color    = MaterialTheme.colorScheme.outlineVariant,
        )

        // ── Display group ──────────────────────────────────────────────────────
        GroupHeader("Display")
        TypeRow("displayLarge",  typo.displayLarge,  "57sp · Hero banners, splash screens")
        TypeRow("displayMedium", typo.displayMedium, "45sp · Marketing headers")
        TypeRow("displaySmall",  typo.displaySmall,  "36sp · Feature titles")

        GroupHeader("Headline")
        TypeRow("headlineLarge",  typo.headlineLarge,  "32sp · Screen-level primary titles")
        TypeRow("headlineMedium", typo.headlineMedium, "28sp · Section headers")
        TypeRow("headlineSmall",  typo.headlineSmall,  "24sp · Sub-section titles")

        GroupHeader("Title")
        TypeRow("titleLarge",  typo.titleLarge,  "22sp · AppBar title, dialog header")
        TypeRow("titleMedium", typo.titleMedium, "16sp · Card title, list header")
        TypeRow("titleSmall",  typo.titleSmall,  "14sp · Dense headers, drawer items")

        GroupHeader("Body")
        TypeRow("bodyLarge",  typo.bodyLarge,  "16sp · Primary readable content")
        TypeRow("bodyMedium", typo.bodyMedium, "14sp · Supporting descriptions")
        TypeRow("bodySmall",  typo.bodySmall,  "12sp · Annotations, helper text")

        GroupHeader("Label")
        TypeRow("labelLarge",  typo.labelLarge,  "14sp · Button text, tab labels")
        TypeRow("labelMedium", typo.labelMedium, "12sp · Chip text, overlines")
        TypeRow("labelSmall",  typo.labelSmall,  "11sp · Captions, badges, metadata")

        Spacer(Modifier.height(spacing.sm))

        // ── Specimen card ──────────────────────────────────────────────────────
        OutlinedCard(modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
            Column(
                modifier = Modifier.padding(spacing.md),
                verticalArrangement = Arrangement.spacedBy(spacing.xxs),
            ) {
                Text("Specimen", style = typo.titleSmall, color = MaterialTheme.colorScheme.primary)
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, modifier = Modifier.padding(vertical = spacing.xxs))
                Text("The quick brown fox", style = typo.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
                Text("jumps over the lazy dog", style = typo.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("ABCDEFGHIJKLMNOPQRSTUVWXYZ 0123456789", style = typo.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("!@#\$%^&*()_+{}|:<>?", style = typo.bodySmall, color = MaterialTheme.colorScheme.outline)
            }
        }
    }
}

@Composable
private fun GroupHeader(name: String) {
    Text(
        text     = name,
        style    = MaterialTheme.typography.labelLarge,
        color    = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(top = AppTheme.spacing.sm),
    )
    HorizontalDivider(color = MaterialTheme.colorScheme.primaryContainer)
}

@Composable
private fun TypeRow(token: String, style: TextStyle, desc: String) {
    val spacing = AppTheme.spacing
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = MaterialTheme.shapes.small,
            )
            .padding(horizontal = spacing.sm, vertical = spacing.xs),
        verticalArrangement = Arrangement.spacedBy(spacing.xxs),
    ) {
        Text(
            text  = token,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text  = "Aa Bb Cc — $token",
            style = style,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text  = desc,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
