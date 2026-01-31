package com.sadiqteam.ridexpress.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavItem("home", "Home", Icons.Default.Home)
    object Services : BottomNavItem("services", "Services", Icons.Default.Settings)
    object Packages : BottomNavItem("packages", "Packages", Icons.Default.Info)
    object About : BottomNavItem("about", "About", Icons.Default.AccountCircle)
}

val bottomNavItems = listOf(
    BottomNavItem.Home,
    BottomNavItem.Services,
    BottomNavItem.Packages,
    BottomNavItem.About
)
