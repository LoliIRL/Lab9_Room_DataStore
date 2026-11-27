package com.example.citytasks.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.citytasks.data.Task
import com.example.citytasks.data.TaskRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate

@OptIn(ExperimentalCoroutinesApi::class)
class TaskListViewModel(private val repository: TaskRepository) : ViewModel() {
    val selectedDate: StateFlow<String> = repository.lastDate
        .map { if (it.isBlank()) LocalDate.now().toString() else it }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), LocalDate.now().toString())
    val tasks: StateFlow<List<Task>> = selectedDate
        .flatMapLatest { date -> repository.getTasks(date) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val sortOrder: StateFlow<String> = repository.sortOrder
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "time_asc")
    fun selectDate(date: String) { viewModelScope.launch { repository.saveLastDate(date) } }
    fun setSortOrder(order: String) { viewModelScope.launch { repository.saveSortOrder(order) } }
    fun deleteTask(task: Task) { viewModelScope.launch { repository.delete(task) } }
}
