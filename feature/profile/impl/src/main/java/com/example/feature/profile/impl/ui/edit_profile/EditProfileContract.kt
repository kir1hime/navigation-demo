package com.example.feature.profile.impl.ui.edit_profile

import com.example.core.base.base_view_model.ViewEffect
import com.example.core.base.base_view_model.ViewEvent
import com.example.core.base.base_view_model.ViewState

internal sealed interface EditProfileContract {
    sealed interface Event : ViewEvent {
        data object OnProfileButtonClick : Event
        data object OnContactsButtonClick : Event
    }

    sealed interface Effect : ViewEffect {
        data object NavigateToProfile : Effect
        data class NavigateToContacts(val title: String) : Effect

    }

    data object State : ViewState

}