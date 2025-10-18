package com.test.partnerkinapp.presentation.screens.conferences

import androidx.lifecycle.SavedStateHandle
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
    private val savedStateHandle: SavedStateHandle,
    private val getConferencesUseCase: GetConferencesUseCase
) : ViewModel() {
    
    private val _state = MutableStateFlow(ConferencesContract.State())
    val state: StateFlow<ConferencesContract.State> = _state.asStateFlow()
    
    private val _effect = Channel<ConferencesContract.Effect>()
    val effect = _effect.receiveAsFlow()
    
    private var hasLoadedData: Boolean
        get() = savedStateHandle.get<Boolean>(KEY_HAS_LOADED) ?: false
        set(value) {
            savedStateHandle[KEY_HAS_LOADED] = value
        }
    
    fun handleEvent(event: ConferencesContract.Event) {
        when (event) {
            is ConferencesContract.Event.LoadConferences -> {
                if (shouldLoadConferences()) {
                    loadConferences()
                }
            }
            is ConferencesContract.Event.Retry -> loadConferences()
            is ConferencesContract.Event.OnConferenceClick -> navigateToDetail(event.conferenceId)
        }
    }
    
    private fun shouldLoadConferences(): Boolean {
        val hasData = _state.value.conferences.isNotEmpty()
        val isLoading = _state.value.isLoading
        val hasError = _state.value.error != null
        
        return !hasData && !isLoading && !hasError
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
                    hasLoadedData = true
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
    
    companion object {
        private const val KEY_HAS_LOADED = "has_loaded_conferences"
    }
}

