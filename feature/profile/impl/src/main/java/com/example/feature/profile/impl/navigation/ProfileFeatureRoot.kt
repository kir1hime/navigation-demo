package com.example.feature.profile.impl.navigation

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.runtime.result.LocalResultEventBus
import androidx.navigation3.ui.NavDisplay
import com.example.feature.profile.api.external_key.ProfileFeatureKey
import com.example.feature.profile.impl.ui.edit_profile.EditProfileContract
import com.example.feature.profile.impl.ui.edit_profile.EditProfileScreen
import com.example.feature.profile.impl.ui.profile.ProfileContract
import com.example.feature.profile.impl.ui.profile.ProfileScreen
import androidx.compose.runtime.State


@Composable
internal fun ProfileFeatureRoot(
    messageState: State<String?>,
    userFirstName: String,
    userLastName: String,
    onExitProfileFeature: () -> Unit,
    navigateToContacts: (String) -> Unit
) {
    val internalBackStack: NavBackStack<InternalKey> = rememberProfileFeatureBackStack(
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

    val context = LocalContext.current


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
                        messageState = messageState,
                        firstName = key.firstName,
                        lastName = key.lastName,
                        onEffect = { effect ->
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

                                is ProfileContract.Effect.ShowToast -> {
                                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT)
                                        .show()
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

                                is EditProfileContract.Effect.NavigateToContacts ->
                                    navigateToContacts(effect.title)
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
        val resultState = LocalResultEventBus.current.conflateAsState<String?>(
            resultKey = "SOME_KEY",
            defaultValue = null
        )

        ProfileFeatureRoot(
            messageState = resultState,
            userFirstName = key.firstName,
            userLastName = key.lastName,
            onExitProfileFeature = navigationCallBacks::onExitFeature,
            navigateToContacts = navigationCallBacks::navigateToContactsFeature
        )

    }
}