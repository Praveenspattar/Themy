package com.themy.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.themy.app.ui.screens.badgood.BadVsGoodScreen
import com.themy.app.ui.screens.components.ComponentsShowcaseScreen
import com.themy.app.ui.screens.home.HomeScreen
import com.themy.app.ui.screens.settings.ThemeSettingsScreen
import com.themy.app.ui.screens.typography.TypographyShowcaseScreen
import com.themy.app.ui.viewmodel.ThemeViewModel

// ─────────────────────────────────────────────────────────────────────────────
// Routes — type-safe route strings as a sealed class
// ─────────────────────────────────────────────────────────────────────────────

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Home       : Screen("home",       "Home",        Icons.Filled.Home)
    object Components : Screen("components", "Components",  Icons.Filled.Widgets)
    object Typography : Screen("typography", "Typography",  Icons.Filled.TextFields)
    object BadVsGood  : Screen("badgood",    "Bad vs Good", Icons.Filled.CheckCircle)
    object Settings   : Screen("settings",   "Settings",    Icons.Filled.Settings)
}

private val bottomNavItems = listOf(
    Screen.Home,
    Screen.Components,
    Screen.Typography,
    Screen.BadVsGood,
    Screen.Settings,
)

// ─────────────────────────────────────────────────────────────────────────────
// AppNavigation
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun AppNavigation(themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surfaceContainer,
            ) {
                bottomNavItems.forEach { screen ->
                    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                    NavigationBarItem(
                        icon  = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label, style = MaterialTheme.typography.labelSmall) },
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                // Pop to start destination to avoid building a large back stack
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState    = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController    = navController,
            startDestination = Screen.Home.route,
            modifier         = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route)       { HomeScreen() }
            composable(Screen.Components.route) { ComponentsShowcaseScreen() }
            composable(Screen.Typography.route) { TypographyShowcaseScreen() }
            composable(Screen.BadVsGood.route)  { BadVsGoodScreen() }
            composable(Screen.Settings.route)   { ThemeSettingsScreen(themeViewModel) }
        }
    }
}
