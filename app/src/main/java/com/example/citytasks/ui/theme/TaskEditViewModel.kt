package com.example.citytasks.ui.theme

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.citytasks.data.Task
import com.example.citytasks.data.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TaskEditViewModel(
    private val repository: TaskRepository,
    savedStateHandle: SavedStateHandle? = null
) : ViewModel() {
    private val taskId: Int = savedStateHandle?.get<Int>("taskId") ?: 0
    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        if (taskId != 0) {
            viewModelScope.launch {
                repository.getTask(taskId).filterNotNull().first().let { task ->
                    _uiState.value = TaskUiState(
                        id = task.id, title = task.title, description = task.description,
                        date = task.date, time = task.time, isEditing = true
                    )
                }
            }
        }
    }
    fun updateTitle(title: String) { _uiState.update { it.copy(title = title) } }
    fun updateDescription(desc: String) { _uiState.update { it.copy(description = desc) } }
    fun updateDate(date: String) { _uiState.update { it.copy(date = date) } }
    fun updateTime(time: String) { _uiState.update { it.copy(time = time) } }
    suspend fun save(): Boolean {
        val state = _uiState.value
        if (state.title.isBlank() || state.date.isBlank() || state.time.isBlank()) return false
        val task = Task(state.id, state.title, state.description, state.date, state.time)
        if (state.isEditing) repository.update(task) else repository.insert(task)
        return true
    }
}
data class TaskUiState(
    val id: Int = 0, val title: String = "", val description: String = "",
    val date: String = "", val time: String = "", val isEditing: Boolean = false
)
