package com.example.testovoe.presentation.conference_screen

sealed interface ConferenceIntent {
    data class NavigateToConferenceDetailsScreen(val conferenceId: Int): ConferenceIntent
}