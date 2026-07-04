package com.example.compose1.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info

sealed class NavDestination(
    val route: String,
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

object Home : NavDestination("home", "Home", Icons.Filled.Home)
object Basics : NavDestination("basics", "Basics", Icons.Filled.Info)
object Layouts : NavDestination("Layouts", "Layouts", Icons.Default.Info)
object Navigation : NavDestination("navigation", "Navigation", Icons.Default.Info)


val navDestinations = listOf(Home, Basics, Layouts, Navigation)