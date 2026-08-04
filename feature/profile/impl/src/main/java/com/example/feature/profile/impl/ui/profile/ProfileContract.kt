package com.example.feature.profile.impl.ui.profile

import com.example.core.base.base_view_model.ViewEffect
import com.example.core.base.base_view_model.ViewEvent
import com.example.core.base.base_view_model.ViewState

internal sealed interface ProfileContract {
    sealed interface Event : ViewEvent {
        data object OnEditProfileButtonClick : Event
        data object OnContactsButtonClick : Event
        data class OnShowToast(val message: String) : Event
    }

    sealed interface Effect : ViewEffect {
        data class NavigateToEditProfile(val firstName: String, val lastName: String) : Effect
        data class NavigateToContacts(val title: String) : Effect
        data class ShowToast(val message: String) : Effect

    }

    data class State(val firstName: String, val lastName: String) : ViewState
}