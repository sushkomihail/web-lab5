package com.example.lab5.models

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.ui.graphics.vector.ImageVector

data class ProfileOption(
    val title: String,
    val icon: ImageVector
)

fun getProfileOptions(): List<ProfileOption> = listOf(
    ProfileOption("Уведомления", Icons.Default.Notifications),
    ProfileOption("Способы оплаты", Icons.Default.Info),
    ProfileOption("История посещений", Icons.AutoMirrored.Filled.List),
    ProfileOption("Помощь", Icons.Default.Info),
    ProfileOption("О приложении", Icons.Default.Info)
)