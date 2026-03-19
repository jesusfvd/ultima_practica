package com.example.listadetareas.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow // IMPORTANTE

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks")
    fun getAllTasks(): Flow<List<TaskEntity>> // Quitamos 'suspend' y añadimos 'Flow'

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity)

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)
}