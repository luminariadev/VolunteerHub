package com.example.volunteerhub.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.volunteerhub.Screen
import com.example.volunteerhub.ui.SplashScreen
import com.example.volunteerhub.ui.auth.LoginScreen
import com.example.volunteerhub.ui.auth.RegisterScreen
import com.example.volunteerhub.ui.auth.RoleSelectionScreen
import com.example.volunteerhub.ui.organization.*
import com.example.volunteerhub.ui.volunteer.VolunteerDashboardScreen
import com.example.volunteerhub.ui.volunteer.VolunteerEditProfileScreen
import com.example.volunteerhub.ui.volunteer.VolunteerHistoryEventScreen
import com.example.volunteerhub.ui.volunteer.VolunteerProfileScreen
import com.example.volunteerhub.ui.volunteer.VolunteerSearchScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // --- AUTH ---
        composable(Screen.Splash.route) { SplashScreen(navController) }
        composable(Screen.Login.route) { LoginScreen(navController) }
        composable(Screen.Register.route) { RegisterScreen(navController) }
        composable(Screen.RoleSelection.route) { RoleSelectionScreen(navController) }

        // --- DASHBOARDS ---
        composable(Screen.OrgDashboard.route) { OrgDashboardScreen(navController) }
        composable(Screen.VolunteerDashboard.route) { VolunteerDashboardScreen(navController) }

        // --- ORGANIZATION SCREENS ---
        composable("event_saya") { OrgEventSayaScreen(navController) }
        composable(Screen.AddEvent.route) { AddEventScreen(navController) }
        composable(Screen.OrgProfile.route) { OrgProfileScreen(navController) }

        // --- VOLUNTEER SCREENS (PERBAIKAN DI SINI) ---

        // JANGAN gunakan string manual "volunteer_search", gunakan rute dari Screen.kt
        composable(Screen.VolunteerSearch.route) {
            VolunteerSearchScreen(navController)
        }

        // JANGAN gunakan string manual "volunteer_profile", gunakan rute dari Screen.kt
        composable(Screen.VolunteerProfile.route) {
            VolunteerProfileScreen(navController)
        }

        // Rute Detail Event
        composable("detail_event/{eventId}") { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")
            // DetailScreen(navController, eventId)
        }

        // Di dalam NavHost
        composable("edit_profile") { VolunteerEditProfileScreen(navController) }

        composable("event_history") { VolunteerHistoryEventScreen(navController) }
    }
}