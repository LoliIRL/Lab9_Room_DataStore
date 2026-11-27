package com.example.citytasks.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class AppContainer(private val context: Context) {
    private val database: TaskDatabase by lazy { TaskDatabase.getDatabase(context) }
    private val taskDao: TaskDao by lazy { database.taskDao() }
    private val settingsRepository: SettingsRepository by lazy { SettingsRepository(context.dataStore) }
    val taskRepository: TaskRepository by lazy { TaskRepository(taskDao, settingsRepository) }
}