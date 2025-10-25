package com.example.testovoe.presentation.conference_details

sealed interface ConferenceDetailsIntent {
    object NavigateToBack: ConferenceDetailsIntent
}