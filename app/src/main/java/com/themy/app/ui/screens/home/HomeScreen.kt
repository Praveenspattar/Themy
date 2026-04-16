package com.themy.app.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.themy.app.ui.tokens.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val spacing = AppTheme.spacing
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.md, vertical = spacing.lg),
        verticalArrangement = Arrangement.spacedBy(spacing.md)
    ) {
        // ── Hero Banner ────────────────────────────────────────────────────────
        HeroBanner()

        Spacer(modifier = Modifier.height(spacing.xs))

        // ── Section header
        Text(
            text  = "What you'll learn",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.SemiBold,
        )

        // ── Learning cards ─────────────────────────────────────────────────────
        LearningCard(
            icon  = Icons.Filled.Palette,
            title = "Theme Architecture",
            desc  = "Color.kt · Type.kt · Shape.kt · Theme.kt — how MaterialTheme is assembled and why the separation matters.",
            tint  = MaterialTheme.colorScheme.primary,
        )
        LearningCard(
            icon  = Icons.Filled.Widgets,
            title = "Component Showcase",
            desc  = "Every M3 component adapting live to the active theme — Buttons, Cards, FAB, TextField, Chips, and more.",
            tint  = MaterialTheme.colorScheme.tertiary,
        )
        LearningCard(
            icon  = Icons.Filled.TextFields,
            title = "Typography System",
            desc  = "All 15 M3 type roles with their correct usage context. Display → Label, and everything in between.",
            tint  = MaterialTheme.colorScheme.secondary,
        )
        LearningCard(
            icon  = Icons.Filled.CheckCircle,
            title = "Bad vs Good Patterns",
            desc  = "See exactly why hardcoded values break at scale — and the correct token-based approach side-by-side.",
            tint  = AppTheme.colors.warning,
        )
        LearningCard(
            icon  = Icons.Filled.Settings,
            title = "Dynamic Theming",
            desc  = "Switch light/dark/system, pick a palette, or enable Material You wallpaper-based colors on Android 12+.",
            tint  = AppTheme.colors.info,
        )

        Spacer(modifier = Modifier.height(spacing.sm))

        // ── Token reference card
        TokenReferenceCard()
    }
}

@Composable
private fun HeroBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.extraLarge)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.secondaryContainer,
                    )
                )
            )
            .padding(AppTheme.spacing.lg),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
            Text(
                text  = "🎨 Themy",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text  = "A hands-on Material Design 3 theming system.\nEvery pixel is driven by a design token.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
            Spacer(modifier = Modifier.height(AppTheme.spacing.xs))
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                modifier = Modifier.padding(vertical = AppTheme.spacing.xxs)
            ) {
                Text(
                    text     = "  minSdk 29 · Material3 · Jetpack Compose · MVVM  ",
                    style    = MaterialTheme.typography.labelSmall,
                    color    = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = AppTheme.spacing.xs, vertical = AppTheme.spacing.xxs)
                )
            }
        }
    }
}

@Composable
private fun LearningCard(
    icon : ImageVector,
    title: String,
    desc : String,
    tint : androidx.compose.ui.graphics.Color,
) {
    ElevatedCard(
        modifier  = Modifier.fillMaxWidth(),
        shape     = MaterialTheme.shapes.medium,
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = AppTheme.elevations.card),
        colors    = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Row(
            modifier            = Modifier.padding(AppTheme.spacing.md),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
            verticalAlignment   = Alignment.Top,
        ) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = tint.copy(alpha = 0.12f),
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector       = icon,
                    contentDescription= null,
                    tint              = tint,
                    modifier          = Modifier.padding(AppTheme.spacing.xs)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xxs)) {
                Text(
                    text  = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text  = desc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun TokenReferenceCard() {
    OutlinedCard(
        modifier  = Modifier.fillMaxWidth(),
        shape     = MaterialTheme.shapes.medium,
        border    = CardDefaults.outlinedCardBorder(),
    ) {
        Column(
            modifier  = Modifier.padding(AppTheme.spacing.md),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)
        ) {
            Text(
                text  = "Token Quick Reference",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            TokenRow(prefix = "MaterialTheme.colorScheme.*", example = "primary, surface, error")
            TokenRow(prefix = "MaterialTheme.typography.*",  example = "displayLarge, bodyMedium")
            TokenRow(prefix = "MaterialTheme.shapes.*",      example = "small, medium, extraLarge")
            TokenRow(prefix = "AppTheme.spacing.*",          example = "xs, md, lg, xxl")
            TokenRow(prefix = "AppTheme.elevations.*",       example = "card, dialog, fab")
            TokenRow(prefix = "AppTheme.colors.*",           example = "success, warning, info")
            TokenRow(prefix = "AppTheme.components.*",       example = "button, card, input")
        }
    }
}

@Composable
private fun TokenRow(prefix: String, example: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
        Text(
            text     = "•",
            style    = MaterialTheme.typography.bodySmall,
            color    = MaterialTheme.colorScheme.primary,
        )
        Column {
            Text(text = prefix,  style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(text = example, style = MaterialTheme.typography.bodySmall,   color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
