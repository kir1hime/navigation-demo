package com.example.feature.profile.impl.ui.edit_profile

import com.example.core.base.base_view_model.ViewEffect
import com.example.core.base.base_view_model.ViewEvent
import com.example.core.base.base_view_model.ViewState

sealed interface EditProfileContract {
    sealed interface Event : ViewEvent {
        data object OnProfileButtonClick : Event
    }

    sealed interface Effect : ViewEffect {
        data object NavigateToProfile : Effect

    }

    data object State : ViewState

}