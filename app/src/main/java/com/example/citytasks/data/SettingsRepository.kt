package com.example.citytasks.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsRepository(private val dataStore: DataStore<Preferences>) {
    companion object {
        val LAST_DATE_KEY = stringPreferencesKey("last_date")
        val SORT_ORDER_KEY = stringPreferencesKey("sort_order")
    }
    val lastDate: Flow<String> = dataStore.data.map { it[LAST_DATE_KEY] ?: "" }
    val sortOrder: Flow<String> = dataStore.data.map { it[SORT_ORDER_KEY] ?: "time_asc" }
    suspend fun saveLastDate(date: String) { dataStore.edit { it[LAST_DATE_KEY] = date } }
    suspend fun saveSortOrder(order: String) { dataStore.edit { it[SORT_ORDER_KEY] = order } }
}