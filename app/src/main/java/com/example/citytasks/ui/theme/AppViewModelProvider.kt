package com.example.citytasks.ui.theme

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.citytasks.CityTasksApplication

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer { TaskListViewModel(cityTasksApplication().container.taskRepository) }
        initializer { TaskEditViewModel(cityTasksApplication().container.taskRepository) }
    }
}
fun CreationExtras.cityTasksApplication(): CityTasksApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as CityTasksApplication)
