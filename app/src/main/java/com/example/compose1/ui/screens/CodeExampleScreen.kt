package com.example.compose1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.compose1.ui.components.TutorialTopAppBar

@Composable
fun CodeExampleScreen(exampleId: String, navController: NavController) {
    val codeExample = getCodeSnippet(exampleId)

    Scaffold(
        topBar = {
            TutorialTopAppBar(
                title = "Source Code",
                canNavigateBack = true,
                navigateUp = { navController.navigateUp() }
            )
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "Interactive Example",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Copy and adapt this snippet into your own Jetpack Compose project.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                color = Color(0xFF1E1E1E), // Dark VS Code style background
                tonalElevation = 8.dp
            ) {
                Column {
                    // Editor Header
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF2D2D2D))
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Terminal,
                            contentDescription = null,
                            tint = Color(0xFF9CDCFE),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.padding(start = 8.dp))
                        Text(
                            text = "MainActivity.kt",
                            color = Color(0xFFCCCCCC),
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    // Code Content
                    Box(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = codeExample,
                            color = Color(0xFFD4D4D4),
                            fontFamily = FontFamily.Monospace,
                            fontSize = 13.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "💡 Pro Tip:",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.padding(start = 8.dp))
                    Text(
                        text = "Use modifiers to chain multiple styling and layout properties together.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

private fun getCodeSnippet(id: String): String {
    return when (id) {
        "composable_functions" -> """
@Composable
fun SimpleGreeting(name: String) {
    Text(
        text = "Hello ${'$'}name!",
        modifier = Modifier.padding(16.dp),
        style = MaterialTheme.typography.headlineMedium
    )
}
        """.trimIndent()

        "state_in_compose" -> """
@Composable
fun Counter() {
    var count by remember { mutableIntStateOf(0) }
    
    Button(onClick = { count++ }) {
        Text("Count is ${'$'}count")
    }
}
        """.trimIndent()

        "recomposition" -> """
@Composable
fun OptimizationExample() {
    val count = remember { mutableIntStateOf(0) }
    Column {
        // Only this text recomposes when count changes
        Text("Click count: ${'$'}{count.intValue}")
        Button(onClick = { count.intValue++ }) {
            Text("Increment")
        }
        // This stays static
        StaticContent()
    }
}
        """.trimIndent()

        "modifiers" -> """
Text(
    text = "Styled Text",
    modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
        .background(Color.Blue)
        .clickable { /* action */ }
)
        """.trimIndent()

        "row_and_column" -> """
Column {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Star, null)
        Text("Favorited")
    }
    Text("This item is in a Column below the Row")
}
        """.trimIndent()

        "box" -> """
Box(modifier = Modifier.size(100.dp)) {
    Image(painter = ..., contentDescription = null)
    Text(
        "Overlay Text",
        modifier = Modifier.align(Alignment.BottomEnd)
    )
}
        """.trimIndent()

        "lazy_column_rows" -> """
LazyColumn {
    items(100) { index ->
        Text("Item #${'$'}index", modifier = Modifier.padding(8.dp))
    }
}
        """.trimIndent()

        "constraint_layout" -> """
ConstraintLayout {
    val (button, text) = createRefs()
    Button(
        onClick = { },
        modifier = Modifier.constrainAs(button) {
            top.linkTo(parent.top, margin = 16.dp)
        }
    ) { Text("Button") }
    Text(
        "Text",
        modifier = Modifier.constrainAs(text) {
            top.linkTo(button.bottom, margin = 16.dp)
        }
    )
}
        """.trimIndent()

        "nav_basics" -> """
val navController = rememberNavController()
NavHost(navController = navController, startDestination = "home") {
    composable("home") { HomeScreen(navController) }
    composable("details") { DetailsScreen(navController) }
}
        """.trimIndent()

        "nav_destinations" -> """
// In your screen
Button(onClick = { 
    navController.navigate("profile") 
}) {
    Text("Go to Profile")
}
        """.trimIndent()

        "nav_arguments" -> """
composable(
    "profile/{userId}",
    arguments = listOf(navArgument("userId") { 
        type = NavType.StringType 
    })
) { backStackEntry ->
    val userId = backStackEntry.arguments?.getString("userId")
    ProfileScreen(userId)
}
        """.trimIndent()

        "deep_links" -> """
val uri = "https://www.example.com"
composable(
    "details",
    deepLinks = listOf(navDeepLink { 
        uriPattern = "${'$'}uri/details" 
    })
) {
    DetailsScreen()
}
        """.trimIndent()

        "nav_animations" -> """
composable(
    "details",
    enterTransition = {
        slideIntoContainer(
            AnimatedContentTransitionScope.SlideDirection.Left
        )
    },
    exitTransition = {
        slideOutOfContainer(
            AnimatedContentTransitionScope.SlideDirection.Right
        )
    }
) { DetailsScreen() }
        """.trimIndent()

        else -> "// Source code snippet not found."
    }
}
