package com.example.testovoe.presentation.conference_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testovoe.data.common.Resource
import com.example.testovoe.domain.usecase.GetConferenceUseCase
import com.example.testovoe.presentation.components.SingleFlowEvent
import com.example.testovoe.presentation.extentions.parseToString
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ConferenceViewModel(
    private val getConferenceUseCase: GetConferenceUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ConferenceState())
    val state = _state.asStateFlow()

    private val _event = SingleFlowEvent<ConferenceEvent>(viewModelScope)
    val event = _event.flow

    init {
        getConference()
    }

    private fun getConference() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = getConferenceUseCase()) {
                is Resource.Success -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            conference = result.data.conferences,
                            error = null
                        )
                    }
                }

                is Resource.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = result.exception.parseToString()
                        )
                    }
                }
            }

        }
    }

    fun processIntent(intent: ConferenceIntent) {
        when (intent) {
            is ConferenceIntent.NavigateToConferenceDetailsScreen -> {
                _event.emit(
                    ConferenceEvent.NavigateToConferenceDetails(
                        conferenceId = intent.conferenceId
                    )
                )

            }
        }
    }

}