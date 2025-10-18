package com.test.partnerkinapp.presentation.screens.detail

import androidx.compose.runtime.Immutable
import com.test.partnerkinapp.data.model.ConferenceDetail

object ConferenceDetailContract {
    
    @Immutable
    data class State(
        val isLoading: Boolean = false,
        val conference: ConferenceDetail? = null,
        val error: String? = null
    )
    
    sealed interface Event {
        data class LoadConferenceDetail(val conferenceId: Int) : Event
        data object Retry : Event
        data object NavigateBack : Event
    }
    
    sealed interface Effect {
        data object NavigateBack : Effect
    }
}

