package com.test.partnerkinapp.presentation.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.partnerkinapp.domain.usecase.GetConferenceDetailUseCase
import com.test.partnerkinapp.domain.util.Result
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ConferenceDetailViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val getConferenceDetailUseCase: GetConferenceDetailUseCase
) : ViewModel() {
    
    private val _state = MutableStateFlow(ConferenceDetailContract.State())
    val state: StateFlow<ConferenceDetailContract.State> = _state
        .asStateFlow()
    
    private val _effect = Channel<ConferenceDetailContract.Effect>()
    val effect = _effect.receiveAsFlow()
    
    private var cachedConferenceId: Int?
        get() = savedStateHandle.get<Int>(KEY_CONFERENCE_ID)
        set(value) {
            savedStateHandle[KEY_CONFERENCE_ID] = value
        }
    
    fun handleEvent(event: ConferenceDetailContract.Event) {
        when (event) {
            is ConferenceDetailContract.Event.LoadConferenceDetail -> {
                if (shouldLoadConference(event.conferenceId)) {
                    loadConferenceDetail(event.conferenceId)
                }
            }
            is ConferenceDetailContract.Event.Retry -> {
                cachedConferenceId?.let { loadConferenceDetail(it) }
            }
            is ConferenceDetailContract.Event.NavigateBack -> navigateBack()
        }
    }
    
    private fun shouldLoadConference(conferenceId: Int): Boolean {
        val currentConference = _state.value.conference
        return currentConference == null || 
               currentConference.id != conferenceId ||
               _state.value.error != null
    }
    
    private fun loadConferenceDetail(conferenceId: Int) {
        cachedConferenceId = conferenceId
        
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            when (val result = getConferenceDetailUseCase(conferenceId)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            conference = result.data,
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
    
    private fun navigateBack() {
        viewModelScope.launch {
            _effect.send(ConferenceDetailContract.Effect.NavigateBack)
        }
    }
    
    companion object {
        private const val KEY_CONFERENCE_ID = "conference_id"
    }
}

