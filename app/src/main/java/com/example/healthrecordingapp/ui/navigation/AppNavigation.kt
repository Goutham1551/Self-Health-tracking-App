package com.example.healthrecordingapp.ui.navigation

// 1. Add necessary animation imports
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.healthrecordingapp.ui.screens.*
import com.example.healthrecordingapp.viewmodel.HealthViewModel

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNavigation(viewModel: HealthViewModel) {
    // 3. Use rememberAnimatedNavController
    val navController = rememberNavController()

    // 4. Use AnimatedNavHost
    NavHost(navController = navController, startDestination = "list") {

        // --- List Screen ---
        composable(
            route = "list"
        ) {
            HealthListScreen(
                viewModel = viewModel,
                onAddClick = { navController.navigate("add") },
                onItemClicked = { id -> navController.navigate("edit/$id") }
            )
        }

        // --- Add Screen ---
        composable(
            route = "add",
            // Define animations when navigating TO this screen
            enterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Up,
                    animationSpec = tween(800)
                )
            },
            // Define animations when navigating AWAY from this screen
            exitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(500)
                )
            }
        ) {
            AddEditHealthScreen(
                viewModel = viewModel,
                entry = null,
                onSave = { navController.popBackStack() },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // --- Edit Screen ---
        composable(
            route = "edit/{id}",
            arguments = listOf(navArgument("id") { type = NavType.LongType }),
            // Define animations when navigating TO this screen from the list
            enterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(500)
                )
            },
            // Define animations when navigating AWAY (e.g., saving and going back)
            exitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(500)
                )
            }
            // popEnter and popExit are automatically handled as the reverse of the above
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L
            // Use observeAsState to make this recompose when data is loaded
            val entries by viewModel.healthEntries.observeAsState(emptyList())
            val entry = entries.find { it.id == id }

            // Show a loading state or handle the case where the entry is not found yet
            if (entry != null) {
                AddEditHealthScreen(
                    viewModel = viewModel,
                    entry = entry,
                    onSave = { navController.popBackStack() },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            // You could add an else block here to show a loading indicator
        }
    }
}
