package com.example.feature.contactslist.impl.ui.contacts

import com.example.core.base.base_view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class ContactsViewModel @Inject constructor() :
    BaseViewModel<ContactsContract.Event, ContactsContract.State, ContactsContract.Effect>() {

    override fun initState() = ContactsContract.State

    override fun handleEvent(event: ContactsContract.Event) {
        when (event) {
            is ContactsContract.Event.OnContactItemClick -> {
                setEffect {
                    ContactsContract.Effect.NavigateToContactDetails(event.index)

                }
            }

            is ContactsContract.Event.OnProfileButtonClick -> {
                setEffect {
                    ContactsContract.Effect.NavigateToProfile("From contacts message")
                }
            }
        }
    }
}