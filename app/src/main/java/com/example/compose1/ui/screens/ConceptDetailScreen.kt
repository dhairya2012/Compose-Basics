package com.example.compose1.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Code
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.compose1.data.ConceptDetail
import com.example.compose1.ui.components.TutorialTopAppBar

@Composable
fun ConceptDetailScreen(conceptId: String, navController: NavHostController) {
    val conceptDetail = getConceptDetail(conceptId)

    Scaffold(
        topBar = {
            TutorialTopAppBar(
                title = "Concept Details",
                canNavigateBack = true,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = conceptDetail.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = conceptDetail.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.2f
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (conceptDetail.codeExampleId != null) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Code,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.padding(start = 8.dp))
                            Text(
                                text = "Practice & Examples",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Ready to see this concept in action? Check out our curated code examples and interactive demos.",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = { navController.navigate("code_example/${conceptDetail.codeExampleId}") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.large,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text(text = "View Code Snippet")
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier
                                    .padding(start = 8.dp)
                                    .size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun getConceptDetail(conceptId: String): ConceptDetail {
    return when (conceptId) {
        "composable_functions" -> ConceptDetail(
            "composable_functions",
            "Composable Functions",
            "Composables are the heart of Jetpack Compose. They are regular Kotlin functions annotated with @Composable that define your UI programmatically. Unlike traditional views, they are declarative—you describe what the UI should look like, and Compose handles the rendering. They are also highly reusable and can be nested to build complex interfaces from simple building blocks.",
            "composable_functions"
        )

        "state_in_compose" -> ConceptDetail(
            "state_in_compose",
            "State & Hoisting",
            "State in Compose refers to any value that can change over time, like the text in a field or a checkbox's value. By using 'remember' and 'mutableStateOf', you create reactive UI elements that automatically update when the data changes. State hoisting is the practice of moving state up to a common ancestor, making your composables stateless, easier to test, and more flexible.",
            "state_in_compose"
        )

        "recomposition" -> ConceptDetail(
            "recomposition",
            "Recomposition Lifecycle",
            "Recomposition is how Compose updates your UI. When a state variable changes, Compose re-executes the composable functions that depend on that state. It is incredibly efficient: it only updates the specific parts of the UI that changed, leaving the rest of the layout untouched. Understanding this lifecycle is key to writing high-performance apps.",
            "recomposition"
        )

        "modifiers" -> ConceptDetail(
            "modifiers",
            "Powerful Modifiers",
            "Modifiers allow you to decorate or augment a composable. You can use them to change its size, layout, and appearance, or to add high-level interactions like clicks, scrolls, and drag gestures. Modifiers follow a specific order—the way you chain them (e.g., padding before background) directly affects the final result.",
            "modifiers"
        )

        "row_and_column" -> ConceptDetail(
            "row_and_column",
            "Row & Column Layouts",
            "Row and Column are the most fundamental layout tools. A Column arranges its children vertically, while a Row arranges them horizontally. They support sophisticated alignment and arrangement options, and you can use the 'weight' modifier to distribute space proportionally among children, creating responsive layouts for any screen size.",
            "row_and_column"
        )

        "box" -> ConceptDetail(
            "box",
            "Box Layout",
            "Box is a layout element that stacks its children on top of each other. This is particularly useful for creating overlays—for example, putting text on top of an image or a badge on top of an icon. You can control the alignment of each child individually within the Box, giving you precise control over overlapping elements.",
            "box"
        )

        "lazy_column_rows" -> ConceptDetail(
            "lazy_column_rows",
            "Lazy Components",
            "When dealing with large lists, standard Columns would be inefficient. LazyColumn and LazyRow are the Compose equivalents of RecyclerView. They only compose and lay out items that are currently visible on the screen. This significantly reduces memory usage and improves performance when displaying hundreds or thousands of items.",
            "lazy_column_rows"
        )

        "constraint_layout" -> ConceptDetail(
            "constraint_layout",
            "ConstraintLayout",
            "ConstraintLayout in Compose allows you to position composables relative to others using a system of constraints. It's powerful for creating complex, flat layouts that would otherwise require deep nesting of Rows and Columns. It provides a flexible way to align elements and create intricate designs that adapt to different screen dimensions.",
            "constraint_layout"
        )

        "nav_basics" -> ConceptDetail(
            "nav_basics",
            "Navigation Basics",
            "Jetpack Navigation for Compose provides a robust framework for handling screen transitions. It centers around a NavHost, which defines your navigation graph, and a NavController, which manages the current state of the backstack. Together, they make it easy to build apps with multiple screens while maintaining a clean architecture.",
            "nav_basics"
        )

        "nav_destinations" -> ConceptDetail(
            "nav_destinations",
            "Defining Destinations",
            "Destinations are the individual screens in your navigation graph. In Compose, you map these destinations to unique string routes. Navigating to a destination is as simple as calling 'navController.navigate(route)'. This approach decoupling the navigation logic from the UI components themselves.",
            "nav_destinations"
        )

        "nav_arguments" -> ConceptDetail(
            "nav_arguments",
            "Passing Arguments",
            "Apps often need to pass data between screens—for example, passing a user ID to a profile page. Compose Navigation allows you to define arguments in your routes, which are then passed to the destination composable. This enables you to build dynamic, data-driven applications with multiple interconnected screens.",
            "nav_arguments"
        )

        "deep_links" -> ConceptDetail(
            "deep_links",
            "Deep Linking",
            "Deep links allow users to jump directly to a specific screen in your app from an external source, like a notification or a web link. Compose Navigation makes it easy to register deep link patterns for your destinations, ensuring a seamless user experience even when the app is launched from outside the typical home screen flow.",
            "deep_links"
        )

        "nav_animations" -> ConceptDetail(
            "nav_animations",
            "Navigation Transitions",
            "To give your app a premium feel, you can add custom animations to your navigation transitions. Instead of abrupt screen changes, you can use fades, slides, and shared element transitions. These animations not only look great but also help users understand the relationship between different screens in your app.",
            "nav_animations"
        )

        else -> ConceptDetail(
            "UNKNOWN",
            "Unknown Concept",
            "We couldn't find information for this specific concept. Please check the ID and try again.",
            null
        )
    }
}
