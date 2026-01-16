package com.yatra.templetrip.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Login : Screen("login")
    object Register : Screen("register")
    object Profile : Screen("profile")
    object Plan : Screen("plan")
    object SavedPlans : Screen("saved_plans")
    object Visits : Screen("visits")
    object Festivals : Screen("festivals")
    object CrowdCalendar : Screen("crowd_calendar")
    object Chatbot : Screen("chatbot")
    object Settings : Screen("settings")
    
    object TempleDetail : Screen("temple/{templeId}") {
        fun createRoute(templeId: String) = "temple/$templeId"
    }
}
