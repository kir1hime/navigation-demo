package com.example.feature.profile.impl.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
internal sealed interface InternalKey : NavKey {
    @Serializable
    data class ProfileViewKey(val firstName: String, val lastName: String) : InternalKey

    @Serializable
    data class EditProfileKey(val firstName: String, val lastName: String) : InternalKey
}

