package com.example.testovoe.presentation.conference_screen

import com.example.testovoe.domain.model.ConferenceDomainModel

data class ConferenceState(
    val isLoading: Boolean = false,
    val conference: List<ConferenceDomainModel.Conference> = emptyList(),
    val error: Int? = null,
)
