package com.example.lab5.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.lab5.models.WorkoutClass
import com.example.lab5.ui.components.SectionTitle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingsScreen() {
    val userBookings = remember { mutableStateOf(emptyList<WorkoutClass>()) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Мои записи") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.tertiary
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.tertiary,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {  },
                icon = { Icon(Icons.Default.Add, "Записаться") },
                text = { Text("Записаться") },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.primary
            )
        }
    ) { paddingValues ->
        if (userBookings.value.isEmpty()) {
            EmptyBookingsState(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        } else {
            BookingsContent(
                bookings = userBookings.value,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                onCancelBooking = {  }
            )
        }
    }
}

@Composable
fun BookingsContent(
    bookings: List<WorkoutClass>,
    modifier: Modifier = Modifier,
    onCancelBooking: (WorkoutClass) -> Unit
) {
    val upcomingBookings = bookings.filter { _ -> true }
    val pastBookings = bookings.filter { _ -> true }

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (upcomingBookings.isNotEmpty()) {
            item {
                SectionTitle(
                    title = "Предстоящие занятия"
                )
            }
            items(upcomingBookings) { booking ->
                BookingCard(
                    booking = booking,
                    isUpcoming = true,
                    onCancel = { onCancelBooking(booking) }
                )
            }
        }

        if (pastBookings.isNotEmpty()) {
            item {
                SectionTitle(
                    title = "Прошедшие занятия"
                )
            }
            items(pastBookings) { booking ->
                BookingCard(
                    booking = booking,
                    isUpcoming = false,
                    onCancel = null
                )
            }
        }
    }
}

@Composable
fun BookingCard(
    booking: WorkoutClass,
    isUpcoming: Boolean,
    onCancel: (() -> Unit)?
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = booking.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = booking.trainer,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                if (isUpcoming) {
                    StatusBadge(text = "Записан", color = Color.Green)
                } else {
                    StatusBadge(text = "Завершено", color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DifficultyBadge(difficulty = booking.difficulty)
            }

            if (isUpcoming && onCancel != null) {
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Отменить запись")
                }
            }
        }
    }
}

@Composable
fun StatusBadge(text: String, color: Color) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color.copy(alpha = 0.2f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun EmptyBookingsState(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.DateRange,
                contentDescription = "Нет записей",
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.tertiary
            )
            Text(
                text = "У вас нет активных записей",
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Запишитесь на первое занятие и начните свой фитнес-путь",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.tertiary,
                textAlign = TextAlign.Center
            )
            Button(
                onClick = {  },
                modifier = Modifier.padding(top = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.primary
                ),
            ) {
                Text("Посмотреть расписание")
            }
        }
    }
}