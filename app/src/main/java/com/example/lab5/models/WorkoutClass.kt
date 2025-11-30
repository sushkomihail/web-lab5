package com.example.lab5.models

data class WorkoutClass(
    val id: String,
    val name: String,
    val trainer: String,
    val time: String,
    val duration: String,
    val maxParticipants: Int,
    val currentParticipants: Int,
    val difficulty: String,
    val imageUrl: String? = null
)