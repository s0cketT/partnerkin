package com.example.testovoe.presentation.conference_screen

sealed interface ConferenceEvent {
    class NavigateToConferenceDetails(val conferenceId: Int) : ConferenceEvent
}