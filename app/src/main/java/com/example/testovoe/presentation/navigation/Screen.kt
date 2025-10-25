package com.example.testovoe.presentation.navigation

sealed class Screen(val route: String) {
    object Conference : Screen("conference")
    object ConferenceDetails : Screen("conference_details/{id}") {
        fun createRoute(id: Int) = "conference_details/$id"
    }
}