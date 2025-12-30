package com.example.volunteerhub

sealed class Screen(val route: String) {
    // --- AUTH ---
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object RoleSelection : Screen("role_selection")

    // --- VOLUNTEER ---
    object VolunteerDashboard : Screen("volunteer_home")
    object VolunteerSearch : Screen("volunteer_search")
    object VolunteerProfile : Screen("volunteer_profile")

    object EditProfile : Screen("edit_profile")

    object EventHistory : Screen("event_history")

    // --- ORGANIZATION ---
    object OrgDashboard : Screen("org_home")
    object AddEvent : Screen("add_event")
    object OrgProfile : Screen("org_profile")
}