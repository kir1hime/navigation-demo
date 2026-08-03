package com.example.feature.profile.impl.ui.profile

import com.example.core.base.base_view_model.BaseViewModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel(assistedFactory = ProfileViewModel.Factory::class)
class ProfileViewModel @AssistedInject constructor(
    @Assisted("firstName") private val firstName: String,
    @Assisted("lastName") private val lastName: String,
    @Assisted("message") private val message: String
) : BaseViewModel<ProfileContract.Event, ProfileContract.State, ProfileContract.Effect>() {

    override fun initState() = ProfileContract.State(firstName = firstName, lastName = lastName)

    init {
        setEffect {
            ProfileContract.Effect.ShowToast(message)
        }
    }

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
        fun create(
            @Assisted("firstName") firstName: String,
            @Assisted("lastName") lastName: String,
            @Assisted("message") message: String
        ): ProfileViewModel
    }
}