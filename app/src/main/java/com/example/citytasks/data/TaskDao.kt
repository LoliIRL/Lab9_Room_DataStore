package com.example.citytasks.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: Task)
    @Update
    suspend fun update(task: Task)
    @Delete
    suspend fun delete(task: Task)
    @Query("SELECT * FROM tasks WHERE date = :date ORDER BY time ASC")
    fun getTasksByDate(date: String): Flow<List<Task>>
    @Query("SELECT * FROM tasks WHERE date = :date ORDER BY title ASC")
    fun getTasksByDateSortTitle(date: String): Flow<List<Task>>
    @Query("SELECT * FROM tasks WHERE date = :date ORDER BY time DESC")
    fun getTasksByDateSortTimeDesc(date: String): Flow<List<Task>>
    @Query("SELECT * FROM tasks WHERE id = :id")
    fun getTaskById(id: Int): Flow<Task?>
}