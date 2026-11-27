package com.example.citytasks.data

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest

@OptIn(ExperimentalCoroutinesApi::class)
class TaskRepository(
    private val taskDao: TaskDao,
    private val settingsRepository: SettingsRepository
) {
    fun getTasks(date: String): Flow<List<Task>> {
        return settingsRepository.sortOrder.flatMapLatest { order ->
            when (order) {
                "title_asc" -> taskDao.getTasksByDateSortTitle(date)
                "time_desc" -> taskDao.getTasksByDateSortTimeDesc(date)
                else -> taskDao.getTasksByDate(date)
            }
        }
    }
    fun getTask(id: Int): Flow<Task?> = taskDao.getTaskById(id)
    suspend fun insert(task: Task) = taskDao.insert(task)
    suspend fun update(task: Task) = taskDao.update(task)
    suspend fun delete(task: Task) = taskDao.delete(task)
    val lastDate: Flow<String> = settingsRepository.lastDate
    val sortOrder: Flow<String> = settingsRepository.sortOrder
    suspend fun saveLastDate(date: String) = settingsRepository.saveLastDate(date)
    suspend fun saveSortOrder(order: String) = settingsRepository.saveSortOrder(order)
}