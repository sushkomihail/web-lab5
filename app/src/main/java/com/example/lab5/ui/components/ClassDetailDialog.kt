package com.example.lab5.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.example.lab5.models.WorkoutClass

@Composable
fun ClassDetailDialog(
    classItem: WorkoutClass,
    onDismiss: () -> Unit,
    onBook: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.primary,
        titleContentColor = MaterialTheme.colorScheme.tertiary,
        textContentColor = MaterialTheme.colorScheme.tertiary,
        title = { Text(classItem.name) },
        text = {
            Column {
                Text("Тренер: ${classItem.trainer}")
                Text("Время: ${classItem.time}")
                Text("Длительность: ${classItem.duration}")
                Text("Сложность: ${classItem.difficulty}")
                Text("Записано: ${classItem.currentParticipants}/${classItem.maxParticipants}")
            }
        },
        confirmButton = {
            Button(
                onClick = onBook,
                enabled = classItem.currentParticipants < classItem.maxParticipants,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text("Записаться")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    contentColor = MaterialTheme.colorScheme.tertiary
                )
            ) {
                Text("Отмена")
            }
        }
    )
}