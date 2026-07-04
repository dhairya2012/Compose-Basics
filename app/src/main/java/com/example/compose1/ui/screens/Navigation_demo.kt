package com.example.compose1.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.compose1.data.Basics
import com.example.compose1.data.Home
import com.example.compose1.data.Layouts
import com.example.compose1.data.Navigation
import com.example.compose1.data.navDestinations

@Composable
fun Navigation_demo() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    

    Scaffold{ innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Home.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { fadeIn() },
            exitTransition = { fadeOut() }
        ) {
            composable(Home.route) {
                HomeScreen(navController)
            }
            composable(Basics.route) {
                BasicsScreen(navController)
            }
            composable(Layouts.route) {
                LayoutScreen(navController)
            }
            composable(Navigation.route) {
                NavigationScreen(navController)
            }
            composable(
                route = "detail/{conceptId}",
                arguments = listOf(navArgument("conceptId") { type = NavType.StringType })
            ) { backStackEntry ->
                val conceptId = backStackEntry.arguments?.getString("conceptId") ?: ""
                ConceptDetailScreen(conceptId = conceptId, navController = navController)
            }
            composable("code_example/{exampleId}") { backStackEntry ->
                val exampleId = backStackEntry.arguments?.getString("exampleId") ?: ""
                CodeExampleScreen(exampleId = exampleId, navController = navController)
            }
        }
    }
}
