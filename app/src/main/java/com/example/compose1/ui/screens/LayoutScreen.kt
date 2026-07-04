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
fun LayoutScreen(navController: NavController) {
    val concepts = listOf(
        Concept(
            id = "row_and_column",
            title = "Row & Column",
            description = "The fundamental linear layouts. Learn how to arrange elements horizontally and vertically with ease."
        ),
        Concept(
            id = "box",
            title = "Box Layout",
            description = "Stack elements on top of each other. Perfect for overlays, background images, and custom components."
        ),
        Concept(
            id = "lazy_column_rows",
            title = "Lazy Components",
            description = "Efficiently handle large datasets. Learn about LazyColumn and LazyRow for high-performance scrolling lists."
        ),
        Concept(
            id = "constraint_layout",
            title = "ConstraintLayout",
            description = "Build complex, flat layouts using constraints. Ideal for intricate designs with multiple dependencies."
        )
    )

    Scaffold(
        topBar = {
            TutorialTopAppBar(
                title = "Layouts & UI",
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
