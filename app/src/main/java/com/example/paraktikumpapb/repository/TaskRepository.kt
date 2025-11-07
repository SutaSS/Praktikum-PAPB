package com.example.paraktikumpapb.repository

import com.example.paraktikumpapb.model.Task
import kotlinx.coroutines.flow.Flow
class TaskRepository(private val taskDao: TaskDao) {
// Fungsi untuk Read: Room sudah menyediakan Flow

    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()
    // Fungsi untuk Create: dipanggil dalam Coroutine
    suspend fun insert(task: Task) {
        taskDao.insertTask(task)
    }
    // Fungsi untuk Update: dipanggil dalam Coroutine
    suspend fun update(task: Task) {
        taskDao.updateTask(task.id, task.title, task.isCompleted)
    }
    // Fungsi untuk Delete: dipanggil dalam Coroutine
    suspend fun delete(task: Task) {
        taskDao.deleteTask(task)
    }
}