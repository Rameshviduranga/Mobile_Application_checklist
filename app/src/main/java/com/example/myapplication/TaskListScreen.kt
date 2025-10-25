package com.example.myapplication


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(navController: NavController, tasks: List<String>) {
    // Scaffold provides the basic Material Design layout structure. [3, 5]
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Field Research Checklist") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // Navigate to the "createTask" screen when the FAB is clicked.
                navController.navigate("createTask")
            }) {
                // Icon for the Floating Action Button. [7, 9]
                Icon(Icons.Filled.Add, contentDescription = "Add a new task")
            }
        }
    ) { innerPadding ->
        // The main content of the screen.
        Box(modifier = Modifier.padding(innerPadding)) {
            if (tasks.isEmpty()) {
                // If the list is empty, show a message in the center.
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No tasks yet. Tap the '+' button to add one.",
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                // If there are tasks, display them in a LazyColumn.
                // LazyColumn is efficient for long lists. [1, 6, 12]
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(tasks) { task ->
                        Text(
                            text = task,
                            modifier = Modifier.padding(
                                horizontal = 16.dp,
                                vertical = 8.dp
                            )
                        )
                        Divider() // Adds a line between tasks.
                    }
                }
            }
        }
    }
}
