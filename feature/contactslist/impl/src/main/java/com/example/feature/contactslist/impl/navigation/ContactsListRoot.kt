package com.example.feature.contactslist.impl.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.feature.contactslist.api.external_key.ContactsListFeatureKey
import com.example.feature.contactslist.impl.ui.contact_details.ContactDetailsContract
import com.example.feature.contactslist.impl.ui.contact_details.ContactDetailsScreen
import com.example.feature.contactslist.impl.ui.contacts.ContactsContract
import com.example.feature.contactslist.impl.ui.contacts.ContactsListScreen


@Composable
internal fun ListFeatureRoot(
    listTitle: String,
    onExitListFeature: () -> Unit
) {
    val internalBackStack = rememberNavBackStack(InternalKey.ContactsListKey)

    BackHandler(enabled = internalBackStack.size > 1) {
        internalBackStack.removeLastOrNull()
    }

    BackHandler(enabled = internalBackStack.size == 1) {
        onExitListFeature()
    }


    NavDisplay(
        backStack = internalBackStack,
        entryProvider = entryProvider {
            entry<InternalKey.ContactsListKey> {
                ContactsListScreen(
                    listTitle = listTitle,
                    onNavigationEffect = { effect ->
                        when (effect) {
                            is ContactsContract.Effect.NavigateToContactDetails -> internalBackStack.add(
                                InternalKey.ContactDetailsKey(effect.index)
                            )

                            is ContactsContract.Effect.NavigateToProfile -> internalBackStack.removeLastOrNull()
                        }
                    }
                )
            }
            entry<InternalKey.ContactDetailsKey> { key ->
                ContactDetailsScreen(index = key.index, onNavigationEffect = { effect ->
                    when (effect) {
                        is ContactDetailsContract.Effect.NavigateToContacts -> internalBackStack.add(
                            InternalKey.ContactsListKey
                        )
                    }
                })
            }
        }
    )
}


fun EntryProviderScope<NavKey>.contactsListFeatureEntryBuilder(
    navigationCallBacks: ContactsListNavigationCallBacks
) {
    entry<ContactsListFeatureKey> { key ->
        ListFeatureRoot(
            key.contactsListTitle,
            onExitListFeature = navigationCallBacks::onExitFeature,
        )
    }
}