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

import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            MyApplicationTheme {
                FieldResearchApp()
            }
        }
    }
}

@Composable
fun FieldResearchApp() {

    val navController = rememberNavController()


    val tasks = remember { mutableStateListOf<String>() }


    NavHost(
        navController = navController,
        startDestination = "taskList"
    ) {

        composable(route = "taskList") {

            TaskListScreen(
                navController = navController,
                tasks = tasks
            )
        }


        composable(route = "createTask") {

            CreateTaskScreen(
                navController = navController,
                onAddTask = { newTask ->
                    tasks.add(newTask)
                }
            )
        }
    }
}
