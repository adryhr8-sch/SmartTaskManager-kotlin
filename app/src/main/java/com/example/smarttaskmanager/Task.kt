package com.example.smarttaskmanager

data class Task(
    val name: String,
    val priority: Int,
    val estimatedHours: Int,
    val completed: Boolean
)
