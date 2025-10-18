package com.test.partnerkinapp.presentation.screens.conferences

import androidx.compose.runtime.Immutable
import com.test.partnerkinapp.data.model.ConferenceItem

object ConferencesContract {
    
    @Immutable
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

