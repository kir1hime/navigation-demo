package com.example.feature.contactslist.api.external_key

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Serializable
data class ContactsListFeatureKey(val contactsListTitle: String) : NavKey


