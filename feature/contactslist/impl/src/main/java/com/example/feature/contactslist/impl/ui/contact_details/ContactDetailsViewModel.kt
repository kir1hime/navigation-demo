package com.example.feature.contactslist.impl.ui.contact_details

import com.example.core.base.base_view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class ContactDetailsViewModel @Inject constructor() :
    BaseViewModel<ContactDetailsContract.Event, ContactDetailsContract.State, ContactDetailsContract.Effect>() {
    override fun initState() = ContactDetailsContract.State

    override fun handleEvent(event: ContactDetailsContract.Event) {
        when (event) {
            is ContactDetailsContract.Event.OnContactButtonClick -> {
                setEffect { ContactDetailsContract.Effect.NavigateToContacts }
            }
        }
    }
}