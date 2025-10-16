package com.test.partnerkinapp.presentation.screens.conferences

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.partnerkinapp.domain.usecase.GetConferencesUseCase
import com.test.partnerkinapp.domain.util.Result
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ConferencesViewModel(
    private val getConferencesUseCase: GetConferencesUseCase
) : ViewModel() {
    
    private val _state = MutableStateFlow(ConferencesContract.State())
    val state: StateFlow<ConferencesContract.State> = _state.asStateFlow()
    
    private val _effect = Channel<ConferencesContract.Effect>()
    val effect = _effect.receiveAsFlow()
    
    init {
        handleEvent(ConferencesContract.Event.LoadConferences)
    }
    
    fun handleEvent(event: ConferencesContract.Event) {
        when (event) {
            is ConferencesContract.Event.LoadConferences -> loadConferences()
            is ConferencesContract.Event.Retry -> loadConferences()
            is ConferencesContract.Event.OnConferenceClick -> navigateToDetail(event.conferenceId)
        }
    }
    
    private fun loadConferences() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            when (val result = getConferencesUseCase()) {
                is Result.Success -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            conferences = result.data,
                            error = null
                        )
                    }
                }
                is Result.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = result.exception.message ?: "Unknown error"
                        )
                    }
                }
                is Result.Loading -> {
                    _state.update { it.copy(isLoading = true) }
                }
            }
        }
    }
    
    private fun navigateToDetail(conferenceId: Int) {
        viewModelScope.launch {
            _effect.send(ConferencesContract.Effect.NavigateToDetail(conferenceId))
        }
    }
}

