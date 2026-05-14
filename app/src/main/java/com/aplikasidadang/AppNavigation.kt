package com.aplikasidadang

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aplikasidadang.ui.screen.DashboardScreen
import com.aplikasidadang.ui.screen.InfoScreen
import com.aplikasidadang.ui.screen.OnboardingScreen
import com.aplikasidadang.ui.screen.SettingsScreen

// Define all navigation routes
sealed class Screen(val route: String, val icon: ImageVector? = null, val title: String? = null) {
    // Main routes
    object Onboarding : Screen("onboarding")
    object Main : Screen("main")

    // Bottom navigation routes
    object Dashboard : Screen("dashboard", Icons.Filled.Home, "Dashboard")
    object Info : Screen("info", Icons.Filled.Info, "Info")
    object Settings : Screen("settings", Icons.Filled.Settings, "Pengaturan")
}
@Composable
fun MainAppContent(
    isDarkMode: Boolean,
    onThemeToggle: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Show bottom bar only in main screens, not in onboarding
    val showBottomBar = currentRoute in listOf(
        Screen.Dashboard.route,
        Screen.Info.route,
        Screen.Settings.route
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        bottomBar = {
            if (showBottomBar) {
                BottomNavigationBar(navController = navController)
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    bottom = if (showBottomBar) innerPadding.calculateBottomPadding() else 0.dp
                )
        ) {
            NavigationGraph(
                navController = navController,
                isDarkMode = isDarkMode,
                onThemeToggle = onThemeToggle
            )
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomNavItems = listOf(
        Screen.Dashboard,
        Screen.Info,
        Screen.Settings
    )

    BottomNavigation(
        backgroundColor = MaterialTheme.colors.surface,
        modifier = Modifier.navigationBarsPadding()
    ) {
        bottomNavItems.forEach { screen ->
            BottomNavigationItem(
                icon = {
                    screen.icon?.let {
                        Icon(
                            imageVector = it,
                            contentDescription = screen.title
                        )
                    }
                },
                label = {
                    screen.title?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.caption
                        )
                    }
                },
                selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                selectedContentColor = MaterialTheme.colors.primary,
                unselectedContentColor = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun NavigationGraph(
    navController: NavHostController,
    isDarkMode: Boolean,
    onThemeToggle: (Boolean) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Onboarding.route
    ) {
        // Onboarding screen (starting point)
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                navController = navController,
                isDarkMode = isDarkMode
            )
        }

        // Main container route (redirects to Dashboard)
        composable(Screen.Main.route) {
            // Immediately navigate to Dashboard
            LaunchedEffect(key1 = Unit) {
                navController.navigate(Screen.Dashboard.route) {
                    popUpTo(Screen.Onboarding.route) {
                        inclusive = true
                    }
                }
            }
        }

        // Dashboard screen
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                navController = navController,
                isDarkMode = isDarkMode
            )
        }

        // Info screen
        composable(Screen.Info.route) {
            InfoScreen(
                navController = navController,
                isDarkMode = isDarkMode
            )
        }

        // Settings screen
        composable(Screen.Settings.route) {
            SettingsScreen(
                navController = navController,
                isDarkMode = isDarkMode,
                onThemeToggle = onThemeToggle
            )
        }
    }
}
