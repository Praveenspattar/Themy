@file:OptIn(ExperimentalLayoutApi::class)

package com.themy.app.ui.screens.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.themy.app.ui.tokens.AppTheme


@Composable
fun ComponentsShowcaseScreen() {
    val spacing = AppTheme.spacing
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.md, vertical = spacing.lg),
        verticalArrangement = Arrangement.spacedBy(spacing.lg)
    ) {
        ScreenHeader(
            title    = "Components",
            subtitle = "Every component reads from MaterialTheme. Switch themes in Settings to see live updates.",
        )

        // ── Buttons ────────────────────────────────────────────────────────────
        ShowcaseSection(title = "Buttons") {
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing.xs),
                verticalAlignment     = Alignment.CenterVertically,
            ) {
                // Filled — highest emphasis
                Button(onClick = {}) {
                    Text("Filled", style = MaterialTheme.typography.labelLarge)
                }
                // Tonal — medium emphasis with secondary container color
                FilledTonalButton(onClick = {}) {
                    Text("Tonal", style = MaterialTheme.typography.labelLarge)
                }
            }
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing.xs),
                verticalAlignment     = Alignment.CenterVertically,
            ) {
                // Outlined — medium emphasis, clear boundary
                OutlinedButton(onClick = {}) {
                    Text("Outlined", style = MaterialTheme.typography.labelLarge)
                }
                // Text — lowest emphasis
                TextButton(onClick = {}) {
                    Text("Text", style = MaterialTheme.typography.labelLarge)
                }
                // Elevated — subtle shadow lift
                ElevatedButton(onClick = {}) {
                    Text("Elevated", style = MaterialTheme.typography.labelLarge)
                }
            }
            // Icon button
            Row(
                horizontalArrangement = Arrangement.spacedBy(spacing.xs),
                verticalAlignment     = Alignment.CenterVertically,
            ) {
                IconButton(onClick = {}) {
                    Icon(Icons.Filled.Favorite, contentDescription = "Like", tint = MaterialTheme.colorScheme.primary)
                }
                FilledIconButton(onClick = {}) {
                    Icon(Icons.Filled.Add, contentDescription = "Add")
                }
                OutlinedIconButton(onClick = {}) {
                    Icon(Icons.Filled.Share, contentDescription = "Share")
                }
            }
        }

        // ── FAB ────────────────────────────────────────────────────────────────
        ShowcaseSection(title = "Floating Action Buttons") {
            Row(
                horizontalArrangement = Arrangement.spacedBy(spacing.sm),
                verticalAlignment     = Alignment.CenterVertically,
            ) {
                SmallFloatingActionButton(onClick = {}) {
                    Icon(Icons.Filled.Add, contentDescription = "Small FAB")
                }
                FloatingActionButton(onClick = {}) {
                    Icon(Icons.Filled.Edit, contentDescription = "FAB")
                }
                LargeFloatingActionButton(onClick = {}) {
                    Icon(Icons.Filled.Star, contentDescription = "Large FAB")
                }
            }
            ExtendedFloatingActionButton(
                onClick = {},
                icon    = { Icon(Icons.Filled.Navigation, contentDescription = null) },
                text    = { Text("Navigate", style = MaterialTheme.typography.labelLarge) },
            )
        }

        // ── Cards ──────────────────────────────────────────────────────────────
        ShowcaseSection(title = "Cards") {
            ElevatedCard(
                modifier  = Modifier.fillMaxWidth(),
                shape     = MaterialTheme.shapes.medium,
                elevation = CardDefaults.elevatedCardElevation(AppTheme.elevations.card),
                colors    = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            ) {
                Text(
                    text     = "Elevated Card",
                    style    = MaterialTheme.typography.titleSmall,
                    color    = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(AppTheme.spacing.md),
                )
                Text(
                    text     = "Uses surfaceContainerLow + elevation. Best for highlighting content that needs lift.",
                    style    = MaterialTheme.typography.bodySmall,
                    color    = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = AppTheme.spacing.md).padding(bottom = AppTheme.spacing.md),
                )
            }

            // Card (= filled variant, the M3 default — there is no 'FilledCard' type)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape    = MaterialTheme.shapes.medium,
                colors   = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Text(
                    text     = "Filled Card (Card)",
                    style    = MaterialTheme.typography.titleSmall,
                    color    = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(AppTheme.spacing.md),
                )
                Text(
                    text     = "Uses secondaryContainer color. Draws attention without full primary emphasis.",
                    style    = MaterialTheme.typography.bodySmall,
                    color    = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = AppTheme.spacing.md).padding(bottom = AppTheme.spacing.md),
                )
            }

            OutlinedCard(
                modifier = Modifier.fillMaxWidth(),
                shape    = MaterialTheme.shapes.medium,
                border   = CardDefaults.outlinedCardBorder(),
            ) {
                Text(
                    text     = "Outlined Card",
                    style    = MaterialTheme.typography.titleSmall,
                    color    = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(AppTheme.spacing.md),
                )
                Text(
                    text     = "Uses outline color for the border. Lowest visual weight — for grouped content.",
                    style    = MaterialTheme.typography.bodySmall,
                    color    = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = AppTheme.spacing.md).padding(bottom = AppTheme.spacing.md),
                )
            }
        }

        // ── Text Fields ────────────────────────────────────────────────────────
        ShowcaseSection(title = "Text Fields") {
            var filled by remember { mutableStateOf("") }
            var outlined by remember { mutableStateOf("") }

            OutlinedTextField(
                value         = outlined,
                onValueChange = { outlined = it },
                label         = { Text("Outlined TextField") },
                leadingIcon   = { Icon(Icons.Filled.Search, contentDescription = null) },
                modifier      = Modifier.fillMaxWidth(),
                shape         = MaterialTheme.shapes.small,
            )
            TextField(
                value         = filled,
                onValueChange = { filled = it },
                label         = { Text("Filled TextField") },
                leadingIcon   = { Icon(Icons.Filled.Person, contentDescription = null) },
                modifier      = Modifier.fillMaxWidth(),
                shape         = MaterialTheme.shapes.extraSmall,
            )
        }

        // ── Chips ──────────────────────────────────────────────────────────────
        ShowcaseSection(title = "Chips") {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(spacing.xs),
                verticalArrangement   = Arrangement.spacedBy(spacing.xs),
            ) {
                AssistChip(
                    onClick = {},
                    label   = { Text("Assist", style = MaterialTheme.typography.labelMedium) },
                    leadingIcon = { Icon(Icons.Filled.Lightbulb, contentDescription = null, Modifier.size(18.dp)) }
                )
                FilterChip(
                    selected = true,
                    onClick  = {},
                    label    = { Text("Filter (on)", style = MaterialTheme.typography.labelMedium) },
                )
                FilterChip(
                    selected = false,
                    onClick  = {},
                    label    = { Text("Filter (off)", style = MaterialTheme.typography.labelMedium) },
                )
                InputChip(
                    selected = false,
                    onClick  = {},
                    label    = { Text("Input", style = MaterialTheme.typography.labelMedium) },
                    trailingIcon = { Icon(Icons.Filled.Close, contentDescription = "Remove", Modifier.size(16.dp)) }
                )
                SuggestionChip(
                    onClick = {},
                    label   = { Text("Suggestion", style = MaterialTheme.typography.labelMedium) }
                )
            }
        }

        // ── Progress & Sliders ─────────────────────────────────────────────────
        ShowcaseSection(title = "Progress & Sliders") {
            var sliderValue by remember { mutableFloatStateOf(0.4f) }

            LinearProgressIndicator(
                progress          = { 0.65f },
                modifier          = Modifier.fillMaxWidth(),
                color             = MaterialTheme.colorScheme.primary,
                trackColor        = MaterialTheme.colorScheme.primaryContainer,
            )
            Spacer(Modifier.height(spacing.xs))
            CircularProgressIndicator(
                color      = MaterialTheme.colorScheme.secondary,
                strokeWidth= 3.dp,
            )
            Slider(
                value         = sliderValue,
                onValueChange = { sliderValue = it },
                modifier      = Modifier.fillMaxWidth(),
                colors        = SliderDefaults.colors(
                    thumbColor       = MaterialTheme.colorScheme.primary,
                    activeTrackColor = MaterialTheme.colorScheme.primary,
                )
            )
        }

        // ── Semantic Colors demo ───────────────────────────────────────────────
        ShowcaseSection(title = "Semantic Colors (AppTheme.colors)") {
            SemanticColorRow(
                label     = "Success",
                color     = AppTheme.colors.success,
                onColor   = AppTheme.colors.onSuccess,
                container = AppTheme.colors.successContainer,
                onContainer = AppTheme.colors.onSuccessContainer,
            )
            SemanticColorRow(
                label       = "Warning",
                color       = AppTheme.colors.warning,
                onColor     = AppTheme.colors.onWarning,
                container   = AppTheme.colors.warningContainer,
                onContainer = AppTheme.colors.onWarningContainer,
            )
            SemanticColorRow(
                label       = "Info",
                color       = AppTheme.colors.info,
                onColor     = AppTheme.colors.onInfo,
                container   = AppTheme.colors.infoContainer,
                onContainer = AppTheme.colors.onInfoContainer,
            )
        }

        Spacer(Modifier.height(spacing.sm))
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Helpers
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun ScreenHeader(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xxs)) {
        Text(title, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground)
        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, modifier = Modifier.padding(top = AppTheme.spacing.xs))
    }
}

@Composable
private fun ShowcaseSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
        Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        content()
    }
}

@Composable
private fun SemanticColorRow(
    label      : String,
    color      : androidx.compose.ui.graphics.Color,
    onColor    : androidx.compose.ui.graphics.Color,
    container  : androidx.compose.ui.graphics.Color,
    onContainer: androidx.compose.ui.graphics.Color,
) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs),
    ) {
        Surface(
            modifier = Modifier.weight(1f).height(48.dp),
            color    = color,
            shape    = MaterialTheme.shapes.small,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(label, style = MaterialTheme.typography.labelSmall, color = onColor)
            }
        }
        Surface(
            modifier = Modifier.weight(1f).height(48.dp),
            color    = container,
            shape    = MaterialTheme.shapes.small,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("${label}Container", style = MaterialTheme.typography.labelSmall, color = onContainer)
            }
        }
    }
}
