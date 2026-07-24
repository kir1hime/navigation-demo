package com.example.feature.contactslist.impl.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
internal sealed interface InternalKey : NavKey {
    @Serializable
    data object ContactsListKey : InternalKey

    @Serializable
    data class ContactDetailsKey(val index: Int) : InternalKey

}