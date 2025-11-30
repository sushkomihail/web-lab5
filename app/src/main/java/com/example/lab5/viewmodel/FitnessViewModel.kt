package com.example.lab5.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab5.models.User
import com.example.lab5.models.WorkoutClass
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class FitnessViewModel : ViewModel() {
    private val _user = mutableStateOf<User?>(null)
    val user get() = _user

    private val _todayClasses = mutableStateOf<List<WorkoutClass>>(emptyList())
    val todayClasses get() = _todayClasses

    private val _isLoading = mutableStateOf(false)
    val isLoading get() = _isLoading

    private val _selectedClass = mutableStateOf<WorkoutClass?>(null)
    val selectedClass get() = _selectedClass

    init {
        loadUserData()
        loadTodayClasses()
    }

    fun loadUserData() {
        _isLoading.value = true

        viewModelScope.launch {
            delay(1000)

            _user.value = User(
                id = "1",
                name = "Михаил Сушко",
                email = "test@mail.com",
                membershipType = "Годовой абонемент",
                membershipExpiry = "2025-12-31"
            )
            _isLoading.value = false
        }
    }

    fun loadTodayClasses() {
        _todayClasses.value = listOf(
            WorkoutClass(
                id = "1",
                name = "Силовая тренировка",
                trainer = "Тренер 1",
                time = "09:00",
                duration = "60 мин",
                maxParticipants = 1,
                currentParticipants = 0,
                difficulty = "Продвинутый",
            ),
            WorkoutClass(
                id = "2",
                name = "Растяжка",
                trainer = "Тренер 2",
                time = "11:00",
                duration = "45 мин",
                maxParticipants = 10,
                currentParticipants = 8,
                difficulty = "Начальный"
            ),
            WorkoutClass(
                id = "3",
                name = "Кардио тренировка",
                trainer = "Тренер 3",
                time = "18:00",
                duration = "50 мин",
                maxParticipants = 1,
                currentParticipants = 0,
                difficulty = "Средний"
            )
        )
    }

    fun selectClass(workoutClass: WorkoutClass) {
        _selectedClass.value = workoutClass
    }

    fun clearSelectedClass() {
        _selectedClass.value = null
    }

    fun bookClass() {
        viewModelScope.launch {
            delay(500)
            loadTodayClasses()
        }
    }
}