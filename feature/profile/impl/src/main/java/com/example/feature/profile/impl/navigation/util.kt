package com.example.feature.profile.impl.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.navigation3.runtime.NavBackStack
import kotlinx.serialization.serializer

@Composable
internal fun rememberProfileFeatureBackStack(vararg elements: InternalKey): NavBackStack<InternalKey> {
    return rememberSerializable(serializer = serializer()) {
        NavBackStack(*elements)
    }
}