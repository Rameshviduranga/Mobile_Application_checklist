package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
// The import below is now corrected to use your project's theme
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Use the corrected theme name here
            MyApplicationTheme {
                FieldResearchApp()
            }
        }
    }
}

@Composable
fun FieldResearchApp() {
    // Create the NavController to handle navigation.
    val navController = rememberNavController()

    // Create the task list state. This is the "single source of truth".
    // It's created here so it can be shared between screens.
    // We use mutableStateListOf so that Compose will automatically
    // recompose the UI whenever this list is modified.
    val tasks = remember { mutableStateListOf<String>() }

    // NavHost is the container for all navigation destinations.
    NavHost(
        navController = navController,
        startDestination = "taskList" // The first screen to show
    ) {
        // Define the "taskList" route.
        composable(route = "taskList") {
            // Show the TaskListScreen, passing it the navController and the tasks list.
            TaskListScreen(
                navController = navController,
                tasks = tasks
            )
        }

        // Define the "createTask" route.
        composable(route = "createTask") {
            // Show the CreateTaskScreen, also passing it the navController and tasks list.
            CreateTaskScreen(
                navController = navController,
                onAddTask = { newTask ->
                    tasks.add(newTask)
                }
            )
        }
    }
}
