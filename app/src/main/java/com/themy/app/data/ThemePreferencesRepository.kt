package com.themy.app.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.themy.app.dataStore
import com.themy.app.ui.theme.ColorOption
import com.themy.app.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Data class representing the persisted theme preferences.
 * Kept simple — pure data, no business logic.
 */
data class ThemePreferences(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val colorOption: ColorOption = ColorOption.PURPLE,
    val isDynamicColor: Boolean = false
)

/**
 * Repository for reading and writing theme preferences using DataStore.
 *
 * DataStore<Preferences> is the modern replacement for SharedPreferences.
 * It's type-safe, suspends on writes (so never blocks the main thread),
 * and exposes data as a Kotlin Flow for reactive UI updates.
 */
class ThemePreferencesRepository(private val context: Context) {

    // ─── DataStore Keys ────────────────────────────────────────────────────────
    private companion object {
        val THEME_MODE_KEY = stringPreferencesKey("theme_mode")
        val COLOR_OPTION_KEY = stringPreferencesKey("color_option")
        val IS_DYNAMIC_COLOR_KEY = booleanPreferencesKey("is_dynamic_color")
    }

    // ─── Read ──────────────────────────────────────────────────────────────────

    /**
     * Emits the latest [ThemePreferences] whenever any stored value changes.
     * Compose collects this as State, so the UI recomposes automatically.
     */
    val themePreferences: Flow<ThemePreferences> = context.dataStore.data.map { prefs ->
        ThemePreferences(
            themeMode = ThemeMode.fromKey(prefs[THEME_MODE_KEY] ?: ThemeMode.SYSTEM.key),
            colorOption = ColorOption.fromKey(prefs[COLOR_OPTION_KEY] ?: ColorOption.PURPLE.key),
            isDynamicColor = prefs[IS_DYNAMIC_COLOR_KEY] ?: false
        )
    }

    // ─── Write ─────────────────────────────────────────────────────────────────

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[THEME_MODE_KEY] = mode.key }
    }

    suspend fun setColorOption(option: ColorOption) {
        context.dataStore.edit { it[COLOR_OPTION_KEY] = option.key }
    }

    suspend fun setDynamicColor(enabled: Boolean) {
        context.dataStore.edit { it[IS_DYNAMIC_COLOR_KEY] = enabled }
    }
}
