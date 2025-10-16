package com.test.partnerkinapp.presentation.screens.conferences

import com.test.partnerkinapp.data.model.ConferenceItem

// MVI Contract
object ConferencesContract {
    
    data class State(
        val isLoading: Boolean = false,
        val conferences: List<ConferenceItem> = emptyList(),
        val error: String? = null
    )
    
    sealed interface Event {
        data object LoadConferences : Event
        data object Retry : Event
        data class OnConferenceClick(val conferenceId: Int) : Event
    }
    
    sealed interface Effect {
        data class NavigateToDetail(val conferenceId: Int) : Effect
    }
}

