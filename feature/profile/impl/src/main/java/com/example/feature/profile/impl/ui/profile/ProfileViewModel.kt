package com.example.feature.profile.impl.ui.profile

import com.example.core.base.base_view_model.BaseViewModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    @Assisted private val firstName: String,
    @Assisted private val lastName: String

) :
    BaseViewModel<ProfileContract.Event, ProfileContract.State, ProfileContract.Effect>() {
    override fun initState() = ProfileContract.State(firstName = firstName, lastName = lastName)

    override fun handleEvent(event: ProfileContract.Event) {
        when (event) {
            is ProfileContract.Event.OnEditProfileButtonClick -> {
                setEffect {
                    ProfileContract.Effect.NavigateToEditProfile(
                        firstName = state.value.firstName,
                        lastName = state.value.lastName
                    )
                }
            }

            is ProfileContract.Event.OnContactsButtonClick -> {
                setEffect {
                    ProfileContract.Effect.NavigateToContacts(title = "Contacts List")
                }
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(firstName: String, lastName: String): ProfileViewModel
    }

}