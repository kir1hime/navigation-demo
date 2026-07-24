package com.example.feature.profile.api.external_key

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data class ProfileFeatureKey(val firstName: String, val lastName: String) : NavKey
