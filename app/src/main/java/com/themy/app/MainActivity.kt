package com.themy.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.themy.app.data.ThemePreferencesRepository
import com.themy.app.ui.navigation.AppNavigation
import com.themy.app.ui.theme.ThemyTheme
import com.themy.app.ui.viewmodel.ThemeViewModel
import com.themy.app.ui.viewmodel.ThemeViewModelFactory

/**
 * MainActivity — the single activity that hosts the entire Compose UI.
 *
 * It has two responsibilities:
 *  1. Observe [ThemeViewModel.uiState] and pass the theme config down to [ThemyTheme].
 *  2. Call [AppNavigation] which sets up the NavHost and all screens.
 *
 * Nothing else. No UI logic here — that belongs in composables.
 */
class MainActivity : ComponentActivity() {

    private val repository by lazy { ThemePreferencesRepository(applicationContext) }

    private val themeViewModel: ThemeViewModel by viewModels {
        ThemeViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge so Compose can draw behind system bars.
        // The theme.xml already has transparent status/nav bars.
        enableEdgeToEdge()

        setContent {
            val uiState by themeViewModel.uiState.collectAsState()

            // ThemyTheme is the root of the entire Compose tree.
            // Changing any value here recomposes the whole app with the new theme.
            ThemyTheme(
                themeMode      = uiState.themeMode,
                colorOption    = uiState.colorOption,
                isDynamicColor = uiState.isDynamicColor,
            ) {
                AppNavigation(themeViewModel = themeViewModel)
            }
        }
    }
}
