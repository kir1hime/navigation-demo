package com.example.feature.contactslist.impl.ui.contact_details

import com.example.core.base.base_view_model.ViewEffect
import com.example.core.base.base_view_model.ViewEvent
import com.example.core.base.base_view_model.ViewState

internal sealed interface ContactDetailsContract {

    sealed interface Event : ViewEvent {
        data object OnContactButtonClick : Event
    }

    sealed interface Effect : ViewEffect {
        data object NavigateToContacts : Effect
    }

    data object State : ViewState
}