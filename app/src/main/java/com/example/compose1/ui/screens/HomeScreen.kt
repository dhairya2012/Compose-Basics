package com.example.compose1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.compose1.data.Basics
import com.example.compose1.data.Layouts
import com.example.compose1.data.Navigation
import com.example.compose1.ui.components.TutorialCard
import com.example.compose1.ui.components.TutorialTopAppBar

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TutorialTopAppBar(
                title = "Compose Masterclass",
                canNavigateBack = false,
                navigateUp = {}
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Master Modern Jetpack Compose",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Welcome to the interactive Jetpack Compose tutorial. Learn how to build production-ready apps with Google's modern toolkit for native UI.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            TutorialCard(
                title = "Fundamentals",
                description = "Master composable functions, state management, and the lifecycle of Compose."
            ) { navController.navigate(Basics.route) }

            TutorialCard(
                title = "Layouts & UI",
                description = "Build beautiful, responsive interfaces using Rows, Columns, Boxes, and Lazy lists."
            ) { navController.navigate(Layouts.route) }

            TutorialCard(
                title = "Navigation",
                description = "Learn how to architect multi-screen apps with NavHost, Deep Links, and transitions."
            ) { navController.navigate(Navigation.route) }

        }
    }
}
