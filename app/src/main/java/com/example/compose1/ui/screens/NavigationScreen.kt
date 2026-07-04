package com.example.compose1.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.compose1.data.Concept
import com.example.compose1.ui.components.ConceptList
import com.example.compose1.ui.components.TutorialTopAppBar

@Composable
fun NavigationScreen(navController: NavController) {
    val concepts = listOf(
        Concept(
            id = "nav_basics",
            title = "Navigation Basics",
            description = "Setup your navigation graph. Learn about NavHost, NavController, and defining routes."
        ),
        Concept(
            id = "nav_destinations",
            title = "Defining Destinations",
            description = "Map your composables to routes. Understand how to navigate between different screens smoothly."
        ),
        Concept(
            id = "nav_arguments",
            title = "Passing Arguments",
            description = "Transfer data between screens safely using typed arguments and modern navigation techniques."
        ),
        Concept(
            id = "deep_links",
            title = "Deep Linking",
            description = "Enable external links to open specific screens in your app. Vital for marketing and user engagement."
        ),
        Concept(
            id = "nav_animations",
            title = "Navigation Transitions",
            description = "Make your app feel premium with custom enter and exit animations between screens."
        )
    )

    Scaffold(
        topBar = {
            TutorialTopAppBar(
                title = "Navigation",
                canNavigateBack = true,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        ConceptList(
            concept = concepts,
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
