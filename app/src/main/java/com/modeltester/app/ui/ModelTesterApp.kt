package com.modeltester.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.modeltester.app.ui.screens.BenchmarkScreen
import com.modeltester.app.ui.screens.CodingScreen
import com.modeltester.app.ui.screens.DebugScreen
import com.modeltester.app.ui.screens.HomeScreen
import com.modeltester.app.ui.screens.SettingsScreen

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Home : Screen("home", "หน้าหลัก", Icons.Default.Home)
    object Benchmark : Screen("benchmark", "Benchmark", Icons.Default.Assessment)
    object Coding : Screen("coding", "Coding", Icons.Default.Code)
    object Debug : Screen("debug", "Debug", Icons.Default.BugReport)
    object Settings : Screen("settings", "ตั้งค่า", Icons.Default.Settings)
}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.Benchmark,
    Screen.Coding,
    Screen.Debug,
    Screen.Settings
)

@Composable
fun ModelTesterApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) { HomeScreen() }
            composable(Screen.Benchmark.route) { BenchmarkScreen() }
            composable(Screen.Coding.route) { CodingScreen() }
            composable(Screen.Debug.route) { DebugScreen() }
            composable(Screen.Settings.route) { SettingsScreen() }
        }
    }
}
