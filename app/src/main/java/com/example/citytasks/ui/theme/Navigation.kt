package com.example.citytasks.ui.theme

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object TaskList : Screen("task_list")
    object TaskEdit : Screen("task_edit?taskId={taskId}") {
        fun createRoute(taskId: Int = 0) = "task_edit?taskId=$taskId"
    }
}
@Composable
fun TasksNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.TaskList.route) {
        composable(Screen.TaskList.route) {
            TaskListScreen(
                onAddTask = { navController.navigate(Screen.TaskEdit.createRoute()) },
                onEditTask = { id -> navController.navigate(Screen.TaskEdit.createRoute(id)) }
            )
        }
        composable(Screen.TaskEdit.route) {
            TaskEditScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}