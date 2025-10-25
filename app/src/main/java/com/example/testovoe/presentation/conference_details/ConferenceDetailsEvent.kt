package com.example.testovoe.presentation.conference_details

sealed interface ConferenceDetailsEvent {
    object NavigateToBack : ConferenceDetailsEvent
}