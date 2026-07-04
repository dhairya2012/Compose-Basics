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
fun BasicsScreen(navController: NavController) {
    val concepts = listOf(
        Concept(
            id = "composable_functions",
            title = "Composable Functions",
            description = "The core building blocks of Compose. Learn how to define UI using functions annotated with @Composable."
        ),
        Concept(
            id = "state_in_compose",
            title = "State & Hoisting",
            description = "Manage dynamic data in your UI. Understand remember, mutableStateOf, and the principles of State Hoisting."
        ),
        Concept(
            id = "recomposition",
            title = "Recomposition Lifecycle",
            description = "Explore how Compose efficiently updates only the parts of the UI that change, and how to optimize it."
        ),
        Concept(
            id = "modifiers",
            title = "Powerful Modifiers",
            description = "Master the art of styling and positioning. Chain modifiers to add padding, clicks, and custom behavior."
        )
    )

    Scaffold(
        topBar = {
            TutorialTopAppBar(
                title = "Fundamentals",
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
