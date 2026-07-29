package com.example.feature.profile.impl.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.feature.profile.api.external_key.ProfileFeatureKey
import com.example.feature.profile.impl.ui.edit_profile.EditProfileContract
import com.example.feature.profile.impl.ui.edit_profile.EditProfileScreen
import com.example.feature.profile.impl.ui.profile.ProfileContract
import com.example.feature.profile.impl.ui.profile.ProfileScreen


@Composable
internal fun ProfileFeatureRoot(
    userFirstName: String,
    userLastName: String,
    onExitProfileFeature: () -> Unit,
    navigateToContacts: (String) -> Unit
) {
    val internalBackStack: NavBackStack<InternalKey> = rememberProfielFeatureBackStack(
        InternalKey.ProfileViewKey(
            firstName = userFirstName,
            lastName = userLastName
        )
    )

    BackHandler(enabled = internalBackStack.size > 1) {
        internalBackStack.removeLastOrNull()
    }

    BackHandler(enabled = internalBackStack.size == 1) {
        onExitProfileFeature()
    }

    NavDisplay(
        backStack = internalBackStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = { key ->
            when (key) {
                is InternalKey.ProfileViewKey -> NavEntry(key) {
                    ProfileScreen(
                        firstName = key.firstName,
                        lastName = key.lastName,
                        onNavigateEffect = { effect ->
                            when (effect) {
                                is ProfileContract.Effect.NavigateToEditProfile -> {
                                    internalBackStack.add(
                                        InternalKey.EditProfileKey(
                                            firstName = effect.firstName,
                                            lastName = effect.lastName
                                        )
                                    )
                                }

                                is ProfileContract.Effect.NavigateToContacts -> {
                                    navigateToContacts(effect.title)
                                }
                            }
                        }
                    )
                }

                is InternalKey.EditProfileKey -> NavEntry(key) {
                    EditProfileScreen(
                        firstName = key.firstName,
                        lastName = key.lastName,
                        onNavigateEffect = { effect ->
                            when (effect) {
                                is EditProfileContract.Effect.NavigateToProfile ->
                                    internalBackStack.removeLastOrNull()
                            }
                        }
                    )
                }
            }
        }
    )
}

fun EntryProviderScope<NavKey>.profileFeatureEntryBuilder(
    navigationCallBacks: ProfileNavigationCallBacks
) {
    entry<ProfileFeatureKey> { key ->
        ProfileFeatureRoot(
            userFirstName = key.firstName,
            userLastName = key.lastName,
            onExitProfileFeature = navigationCallBacks::onExitFeature,
            navigateToContacts = navigationCallBacks::navigateToContactsFeature
        )
    }
}