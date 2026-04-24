package com.example.todoapp.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.Data.RoomDataBase.TaskDataBase
import com.example.todoapp.Data.RoomDataBase.TaskItem
import com.example.todoapp.Repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application): AndroidViewModel(application) {

    private val dao = TaskDataBase.getDatabase(application).taskdao()

    private val repository = TaskRepository(dao)

    val allTasks : StateFlow<List<TaskItem>> = repository.getAllTasks().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addTask(task : TaskItem) = viewModelScope.launch {
        repository.insertTask(task)
    }

    fun updateTask(task : TaskItem) = viewModelScope.launch {
        repository.updateTask(task)
    }

    fun deleteTask(task : TaskItem) = viewModelScope.launch {
        repository.deleteTask(task)
    }
}

