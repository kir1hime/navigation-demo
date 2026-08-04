package com.example.feature.contactslist.impl.ui.contacts

import com.example.core.base.base_view_model.ViewEffect
import com.example.core.base.base_view_model.ViewEvent
import com.example.core.base.base_view_model.ViewState

internal sealed interface ContactsContract {
    sealed interface Event : ViewEvent {
        data class OnContactItemClick(val index: Int) : Event
        data object OnProfileButtonClick : Event
    }

    sealed interface Effect : ViewEffect {
        data class NavigateToContactDetails(val index: Int) : Effect
        data class NavigateToProfile(val backMessage: String) : Effect
    }

    data object State : ViewState
}