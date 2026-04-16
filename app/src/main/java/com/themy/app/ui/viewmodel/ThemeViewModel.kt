package com.themy.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.themy.app.data.ThemePreferencesRepository
import com.themy.app.ui.theme.ColorOption
import com.themy.app.ui.theme.ThemeMode
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * UI state for the entire theme system.
 * A single data class keeps state coherent — no race conditions between
 * separate StateFlows for themeMode vs colorOption.
 */
data class ThemeUiState(
    val themeMode     : ThemeMode   = ThemeMode.SYSTEM,
    val colorOption   : ColorOption = ColorOption.PURPLE,
    val isDynamicColor: Boolean     = false,
)

/**
 * ThemeViewModel — MVVM state holder for theme preferences.
 *
 * ── ARCHITECTURE DECISIONS ────────────────────────────────────────────────────
 * 1. StateFlow (not LiveData): Native Kotlin, works seamlessly with Compose's
 *    collectAsStateWithLifecycle(), and supports backpressure handling.
 *
 * 2. SharingStarted.WhileSubscribed(5000): The Flow stays active for 5 seconds
 *    after the last subscriber leaves (e.g. screen rotates). This prevents
 *    re-reading DataStore on every configuration change.
 *
 * 3. No business logic in ViewModel: All reads/writes go through the repository.
 *    The ViewModel only orchestrates — it doesn't know HOW DataStore works.
 */
class ThemeViewModel(
    private val repository: ThemePreferencesRepository
) : ViewModel() {

    val uiState: StateFlow<ThemeUiState> = repository.themePreferences
        .map { prefs ->
            ThemeUiState(
                themeMode      = prefs.themeMode,
                colorOption    = prefs.colorOption,
                isDynamicColor = prefs.isDynamicColor,
            )
        }
        .stateIn(
            scope            = viewModelScope,
            started          = SharingStarted.WhileSubscribed(5_000),
            initialValue     = ThemeUiState()
        )

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setColorOption(option: ColorOption) {
        viewModelScope.launch { repository.setColorOption(option) }
    }

    fun setDynamicColor(enabled: Boolean) {
        viewModelScope.launch { repository.setDynamicColor(enabled) }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Factory — needed because ThemeViewModel has a constructor parameter.
// Without Hilt/Koin, we provide the factory manually in MainActivity.
// ─────────────────────────────────────────────────────────────────────────────

class ThemeViewModelFactory(
    private val repository: ThemePreferencesRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ThemeViewModel::class.java)) {
            return ThemeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
