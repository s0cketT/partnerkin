package com.example.testovoe.presentation.conference_details

import com.example.testovoe.domain.model.ConferenceDetailsDomainModel

data class ConferenceDetailsState(
    val isLoading: Boolean = false,
    val conference: ConferenceDetailsDomainModel? = null,
    val error: Int? = null
)
