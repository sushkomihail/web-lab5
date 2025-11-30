package com.example.lab5.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab5.ui.screens.BookingsScreen
import com.example.lab5.ui.screens.HomeScreen
import com.example.lab5.ui.screens.ProfileScreen
import com.example.lab5.ui.screens.ScheduleScreen

@Composable
fun FitnessAppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = BottomNavigationScreens.Home.route
    ) {
        composable(BottomNavigationScreens.Home.route) {
            HomeScreen()
        }
        composable(BottomNavigationScreens.Schedule.route) {
            ScheduleScreen()
        }
        composable(BottomNavigationScreens.Bookings.route) {
            BookingsScreen()
        }
        composable(BottomNavigationScreens.Profile.route) {
            ProfileScreen()
        }
    }
}

sealed class BottomNavigationScreens(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavigationScreens(
        route = "home",
        title = "Главная",
        icon = Icons.Default.Home
    )

    object Schedule : BottomNavigationScreens(
        route = "schedule",
        title = "Расписание",
        icon = Icons.Default.DateRange
    )

    object Bookings : BottomNavigationScreens(
        route = "bookings",
        title = "Мои записи",
        icon = Icons.Default.Info
    )

    object Profile : BottomNavigationScreens(
        route = "profile",
        title = "Профиль",
        icon = Icons.Default.Person
    )
}