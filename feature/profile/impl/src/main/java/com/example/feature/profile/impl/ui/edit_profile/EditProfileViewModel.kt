package com.example.feature.profile.impl.ui.edit_profile

import com.example.core.base.base_view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class EditProfileViewModel @Inject constructor() :
    BaseViewModel<EditProfileContract.Event, EditProfileContract.State, EditProfileContract.Effect>() {

    override fun initState() = EditProfileContract.State


    override fun handleEvent(event: EditProfileContract.Event) {
        when (event) {
            is EditProfileContract.Event.OnProfileButtonClick -> {
                setEffect { EditProfileContract.Effect.NavigateToProfile }
            }

            is EditProfileContract.Event.OnContactsButtonClick -> {
                setEffect { EditProfileContract.Effect.NavigateToContacts("Contacts (Navigated from edit profile)") }
            }
        }
    }
}