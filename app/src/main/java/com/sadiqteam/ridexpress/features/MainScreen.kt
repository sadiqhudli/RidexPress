package com.sadiqteam.ridexpress.features

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sadiqteam.ridexpress.navigation.BottomNavItem
import com.sadiqteam.ridexpress.ui.components.BottomNavigationBar

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = { BottomNavigationBar(navController = navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Home.route) {
                HomeScreen()
            }
            composable(BottomNavItem.Services.route) {
                ServicesScreen()
            }
            composable(BottomNavItem.Packages.route) {
                PackagesScreen()
            }
            composable(BottomNavItem.About.route) {
                AboutScreen()
            }
        }
    }
}
