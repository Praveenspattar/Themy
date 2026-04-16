package com.themy.app.ui.screens.settings

import android.os.Build
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoMode
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.themy.app.R
import com.themy.app.ui.theme.ColorOption
import com.themy.app.ui.theme.ThemeMode
import com.themy.app.ui.tokens.AppTheme
import com.themy.app.ui.viewmodel.ThemeViewModel

@Composable
fun ThemeSettingsScreen(viewModel: ThemeViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val spacing = AppTheme.spacing
    val isDynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.md, vertical = spacing.lg),
        verticalArrangement = Arrangement.spacedBy(spacing.lg)
    ) {
        // ── Screen Header ──────────────────────────────────────────────────────
        Text(
            text  = "Theme Settings",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text  = "Changes apply instantly — no restart required.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        // ── 1. Theme Mode ──────────────────────────────────────────────────────
        SectionLabel("1. Theme Mode")
        ThemeModeSelector(
            currentMode = uiState.themeMode,
            onModeSelected = viewModel::setThemeMode,
        )

        // ── 2. Dynamic Color (Material You) ───────────────────────────────────
        SectionLabel("2. Dynamic Color (Material You)")
        DynamicColorToggle(
            isDynamicColor    = uiState.isDynamicColor,
            isDynamicSupported = isDynamicSupported,
            onToggle           = viewModel::setDynamicColor,
        )

        // If dynamic is ON, show a hint explaining palette is disabled
        AnimatedVisibility(visible = uiState.isDynamicColor && isDynamicSupported) {
            InfoBanner(message = stringResource(R.string.dynamic_color_active_hint))
        }

        // ── 3. Color Palette ───────────────────────────────────────────────────
        // Greyed out (alpha) and non-interactive when dynamic color is ON.
        // This is intentional: dynamic color REPLACES the palette, not supplements it.
        SectionLabel("3. Color Palette")
        ColorPaletteSelector(
            selectedOption   = uiState.colorOption,
            onOptionSelected = viewModel::setColorOption,
            // Palette is disabled when dynamic color is active
            enabled          = !uiState.isDynamicColor || !isDynamicSupported,
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Theme Mode Selector — SegmentedButton group
// ─────────────────────────────────────────────────────────────────────────────

private data class ThemeModeOption(
    val mode : ThemeMode,
    val label: String,
    val icon : ImageVector,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ThemeModeSelector(
    currentMode   : ThemeMode,
    onModeSelected: (ThemeMode) -> Unit,
) {
    val options = listOf(
        ThemeModeOption(ThemeMode.LIGHT,  "Light",  Icons.Filled.LightMode),
        ThemeModeOption(ThemeMode.DARK,   "Dark",   Icons.Filled.DarkMode),
        ThemeModeOption(ThemeMode.SYSTEM, "System", Icons.Filled.AutoMode),
    )
    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        options.forEachIndexed { index, option ->
            SegmentedButton(
                shape    = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
                onClick  = { onModeSelected(option.mode) },
                selected = currentMode == option.mode,
                icon     = { SegmentedButtonDefaults.Icon(active = currentMode == option.mode) },
                label    = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xxs),
                        verticalAlignment     = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = option.icon,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(option.label, style = MaterialTheme.typography.labelMedium)
                    }
                }
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Dynamic Color Toggle
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun DynamicColorToggle(
    isDynamicColor    : Boolean,
    isDynamicSupported: Boolean,
    onToggle          : (Boolean) -> Unit,
) {
    ElevatedCard(
        modifier  = Modifier.fillMaxWidth(),
        shape     = MaterialTheme.shapes.medium,
        elevation = CardDefaults.elevatedCardElevation(AppTheme.elevations.card),
        colors    = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Row(
            modifier  = Modifier
                .padding(AppTheme.spacing.md)
                .then(if (!isDynamicSupported) Modifier.alpha(0.45f) else Modifier),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs),
                    verticalAlignment     = Alignment.CenterVertically,
                ) {
                    Text(
                        text  = stringResource(R.string.dynamic_color_label),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    if (!isDynamicSupported) {
                        Icon(
                            imageVector       = Icons.Filled.Lock,
                            contentDescription= "Unavailable",
                            tint              = MaterialTheme.colorScheme.outline,
                            modifier          = Modifier.size(16.dp),
                        )
                    }
                }
                Text(
                    text  = if (isDynamicSupported)
                        stringResource(R.string.dynamic_color_supported)
                    else
                        stringResource(R.string.dynamic_color_unsupported),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Switch(
                checked         = isDynamicColor && isDynamicSupported,
                onCheckedChange = if (isDynamicSupported) onToggle else null,
                enabled         = isDynamicSupported,
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Color Palette Selector
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun ColorPaletteSelector(
    selectedOption  : ColorOption,
    onOptionSelected: (ColorOption) -> Unit,
    enabled         : Boolean,
) {
    ElevatedCard(
        modifier  = Modifier
            .fillMaxWidth()
            .then(if (!enabled) Modifier.alpha(0.45f) else Modifier),
        shape     = MaterialTheme.shapes.medium,
        elevation = CardDefaults.elevatedCardElevation(AppTheme.elevations.card),
        colors    = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
        )
    ) {
        Column(modifier = Modifier.padding(AppTheme.spacing.md), verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md)) {
            Text(
                text  = "Select primary seed color",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                ColorOption.entries.forEach { option ->
                    ColorDot(
                        option   = option,
                        selected = option == selectedOption,
                        enabled  = enabled,
                        onClick  = { if (enabled) onOptionSelected(option) },
                    )
                }
            }
            // Show selected name
            Text(
                text  = "Selected: ${selectedOption.label}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun ColorDot(
    option  : ColorOption,
    selected: Boolean,
    enabled : Boolean,
    onClick : () -> Unit,
) {
    val borderWidth = if (selected) 3.dp else 0.dp
    val size        = if (selected) 44.dp else 36.dp

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xxs),
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(option.seed)
                .border(borderWidth, MaterialTheme.colorScheme.onSurface, CircleShape)
                .clickable(enabled = enabled, onClick = onClick),
        )
        Text(
            text  = option.label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Reusable helpers
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun SectionLabel(text: String) {
    Text(
        text  = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary,
    )
}

@Composable
private fun InfoBanner(message: String) {
    Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.secondaryContainer,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text     = message,
            style    = MaterialTheme.typography.bodySmall,
            color    = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier.padding(AppTheme.spacing.sm),
        )
    }
}
