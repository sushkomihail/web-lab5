package com.example.lab5.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab5.ui.components.ClassDetailDialog
import com.example.lab5.viewmodel.FitnessViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScheduleScreen(
    modifier: Modifier = Modifier,
    viewModel: FitnessViewModel = viewModel()
) {
    val classes = viewModel.todayClasses.value
    val selectedClass = viewModel.selectedClass.value
    val selectedDate = remember { mutableStateOf(getCurrentDate()) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Расписание") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.tertiary
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.tertiary,
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            DateSelector(
                selectedDate = selectedDate.value,
                onDateSelected = { newDate -> selectedDate.value = newDate }
            )

            Spacer(modifier = Modifier.height(16.dp))
            TimeFilterSection()
            Spacer(modifier = Modifier.height(16.dp))

            if (classes.isEmpty()) {
                EmptyScheduleState()
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(classes) { workoutClass ->
                        WorkoutClassItem(
                            workoutClass = workoutClass,
                            onClassClick = { viewModel.selectClass(workoutClass) }
                        )
                    }
                }
            }
        }

        selectedClass?.let { classItem ->
            ClassDetailDialog(
                classItem = classItem,
                onDismiss = { viewModel.clearSelectedClass() },
                onBook = {
                    viewModel.bookClass()
                    viewModel.clearSelectedClass()
                }
            )
        }
    }
}

@Composable
fun DateSelector(
    selectedDate: String,
    onDateSelected: (String) -> Unit
) {
    val dates = remember {
        listOf(
            "Сегодня" to getCurrentDate(),
            "Завтра" to getTomorrowDate(),
            "Послезавтра" to getDayAfterTomorrowDate()
        )
    }
    Column(
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Выберите дату",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            dates.forEach { (displayDate, actualDate) ->
                DateChip(
                    text = displayDate,
                    isSelected = selectedDate == actualDate,
                    onClick = { onDateSelected(actualDate) }
                )
            }
        }
    }
}

@Composable
fun DateChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    val backgroundColor = if (isSelected) MaterialTheme.colorScheme.secondary
    else MaterialTheme.colorScheme.tertiary
    val contentColor = MaterialTheme.colorScheme.primary

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = contentColor,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun TimeFilterSection() {
    val timeFilters = listOf("Все", "6:00-12:00", "12:00-18:00")
    val selectedFilter = remember { mutableStateOf("Все") }

    Column(
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Время дня",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            timeFilters.forEach { filter ->
                FilterChip(
                    text = filter,
                    isSelected = selectedFilter.value == filter,
                    onClick = { selectedFilter.value = filter }
                )
            }
        }
    }
}

@Composable
fun FilterChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    val backgroundColor = if (isSelected) MaterialTheme.colorScheme.secondary
    else MaterialTheme.colorScheme.tertiary
    val contentColor = MaterialTheme.colorScheme.primary

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
        )
    }
}

@Composable
fun EmptyScheduleState() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.DateRange,
                contentDescription = "Нет занятий",
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.tertiary
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "На выбранную дату занятий нет",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.tertiary
            )
            Text(
                text = "Попробуйте выбрать другую дату",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

fun getCurrentDate(): String = java.text.SimpleDateFormat("yyyy-MM-dd",
    java.util.Locale.getDefault()).format(java.util.Date())

fun getTomorrowDate(): String {
    val calendar = java.util.Calendar.getInstance()
    calendar.add(java.util.Calendar.DAY_OF_YEAR, 1)
    return java.text.SimpleDateFormat("yyyy-MM-dd",
        java.util.Locale.getDefault()).format(calendar.time)
}

fun getDayAfterTomorrowDate(): String {
    val calendar = java.util.Calendar.getInstance()
    calendar.add(java.util.Calendar.DAY_OF_YEAR, 2)
    return java.text.SimpleDateFormat("yyyy-MM-dd",
        java.util.Locale.getDefault()).format(calendar.time)
}