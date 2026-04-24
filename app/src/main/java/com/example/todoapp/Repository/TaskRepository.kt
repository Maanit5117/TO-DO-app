package com.example.todoapp.Repository

import com.example.todoapp.Data.RoomDataBase.TaskDao
import com.example.todoapp.Data.RoomDataBase.TaskItem
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao : TaskDao) {
    fun getAllTasks(): Flow<List<TaskItem>> {
        return dao.GetAllTasks()
    }

    suspend fun insertTask(task: TaskItem) = dao.insert(task)

    suspend fun updateTask(task: TaskItem) = dao.update(task)

    suspend fun deleteTask(task: TaskItem) = dao.delete(task)
}