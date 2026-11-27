package com.example.citytasks.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.citytasks.data.Task
import java.time.LocalDate
// Импортируем из папки theme, где они реально лежат:
import com.example.citytasks.ui.theme.AppViewModelProvider
import com.example.citytasks.ui.theme.TaskListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    onAddTask: () -> Unit, onEditTask: (Int) -> Unit,
    viewModel: TaskListViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val tasks by viewModel.tasks.collectAsState()
    val selectedDate by viewModel.selectedDate.collectAsState()
    var showDatePicker by remember { mutableStateOf(false) }
    var showSortMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Мои задачи") },
                actions = {
                    IconButton(onClick = { showSortMenu = true }) { Text("⇅") }
                    DropdownMenu(expanded = showSortMenu, onDismissRequest = { showSortMenu = false }) {
                        DropdownMenuItem(text = { Text("По времени ↑") }, onClick = { viewModel.setSortOrder("time_asc"); showSortMenu = false })
                        DropdownMenuItem(text = { Text("По времени ↓") }, onClick = { viewModel.setSortOrder("time_desc"); showSortMenu = false })
                        DropdownMenuItem(text = { Text("По алфавиту") }, onClick = { viewModel.setSortOrder("title_asc"); showSortMenu = false })
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddTask) { Icon(Icons.Default.Add, contentDescription = "Добавить") }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { val c = LocalDate.parse(selectedDate); viewModel.selectDate(c.minusDays(1).toString()) }) { Text("◀") }
                Text(selectedDate, modifier = Modifier.weight(1f).clickable { showDatePicker = true }, style = MaterialTheme.typography.titleMedium)
                IconButton(onClick = { val c = LocalDate.parse(selectedDate); viewModel.selectDate(c.plusDays(1).toString()) }) { Text("▶") }
                IconButton(onClick = { showDatePicker = true }) { Icon(Icons.Default.DateRange, contentDescription = "Календарь") }
            }
            if (showDatePicker) {
                val datePickerState = rememberDatePickerState()
                DatePickerDialog(
                    onDismissRequest = { showDatePicker = false },
                    confirmButton = {
                        TextButton(onClick = {
                            datePickerState.selectedDateMillis?.let { millis ->
                                val date = java.time.Instant.ofEpochMilli(millis).atZone(java.time.ZoneId.systemDefault()).toLocalDate().toString()
                                viewModel.selectDate(date)
                            }
                            showDatePicker = false
                        }) { Text("OK") }
                    }
                ) { DatePicker(state = datePickerState) }
            }
            Spacer(Modifier.height(16.dp))
            if (tasks.isEmpty()) {
                Text("Нет задач на этот день", modifier = Modifier.padding(16.dp))
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(tasks, key = { it.id }) { task ->
                        Card(modifier = Modifier.fillMaxWidth().clickable { onEditTask(task.id) }) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(task.title, style = MaterialTheme.typography.titleMedium)
                                    Text("${task.time}  ${task.description}", style = MaterialTheme.typography.bodySmall)
                                }
                                IconButton(onClick = { viewModel.deleteTask(task) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Удалить")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}