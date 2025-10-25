package com.example.testovoe.presentation.conference_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testovoe.data.common.Resource
import com.example.testovoe.domain.usecase.GetConferenceDetailsUseCase
import com.example.testovoe.presentation.components.SingleFlowEvent
import com.example.testovoe.presentation.extentions.parseToString
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ConferenceDetailsViewModel(
    private val id: Int,
    private val getConferenceDetailsUseCase: GetConferenceDetailsUseCase
): ViewModel() {

    private val _state = MutableStateFlow(ConferenceDetailsState())
    val state = _state.asStateFlow()

    private val _event = SingleFlowEvent<ConferenceDetailsEvent>(viewModelScope)
    val event = _event.flow

    init {
        loadConferenceDetails(id)
    }

    fun loadConferenceDetails(id: Int) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = getConferenceDetailsUseCase(id)) {
                is Resource.Success -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            conference = result.data,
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

    fun processIntent(intent: ConferenceDetailsIntent) {
        when (intent) {
            ConferenceDetailsIntent.NavigateToBack -> {
                _event.emit(
                    ConferenceDetailsEvent.NavigateToBack
                )
            }
        }
    }

}