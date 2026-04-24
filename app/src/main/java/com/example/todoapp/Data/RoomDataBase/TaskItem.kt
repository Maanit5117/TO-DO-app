package com.example.todoapp.Data.RoomDataBase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskItem(

    @PrimaryKey(autoGenerate = true)
    val id: Int,

    val taskName: String,
    val isDone: Boolean = false,
)
