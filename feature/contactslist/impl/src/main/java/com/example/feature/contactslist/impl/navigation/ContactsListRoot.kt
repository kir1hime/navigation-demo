package com.example.feature.contactslist.impl.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.runtime.result.LocalResultEventBus
import androidx.navigation3.runtime.result.rememberResultEventBusNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.feature.contactslist.api.external_key.ContactsListFeatureKey
import com.example.feature.contactslist.impl.ui.contact_details.ContactDetailsContract
import com.example.feature.contactslist.impl.ui.contact_details.ContactDetailsScreen
import com.example.feature.contactslist.impl.ui.contacts.ContactsContract
import com.example.feature.contactslist.impl.ui.contacts.ContactsListScreen


@Composable
internal fun ContactsListFeatureRoot(
    listTitle: String,
    onExitListFeature: (String) -> Unit
) {
    val internalBackStack = rememberNavBackStack(InternalKey.ContactsListKey)

    BackHandler(enabled = internalBackStack.size > 1) {
        internalBackStack.removeLastOrNull()
    }

    BackHandler(enabled = internalBackStack.size == 1) {
        onExitListFeature("Some message")
    }

    NavDisplay(
        backStack = internalBackStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
            rememberResultEventBusNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<InternalKey.ContactsListKey> {
                ContactsListScreen(
                    listTitle = listTitle,
                    onNavigationEffect = { effect ->
                        when (effect) {
                            is ContactsContract.Effect.NavigateToContactDetails -> internalBackStack.add(
                                InternalKey.ContactDetailsKey(effect.index)
                            )

                            is ContactsContract.Effect.NavigateToProfile -> {
                                onExitListFeature(effect.backMessage)
                            }

                        }
                    }
                )
            }
            entry<InternalKey.ContactDetailsKey> { key ->

                ContactDetailsScreen(
                    index = key.index,
                    onNavigationEffect = { effect ->
                        when (effect) {
                            is ContactDetailsContract.Effect.NavigateToContacts -> internalBackStack.removeLastOrNull()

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
        val resultBus = LocalResultEventBus.current

        ContactsListFeatureRoot(
            key.contactsListTitle,
            onExitListFeature = { message ->
                resultBus.sendResult(resultKey = "SOME_KEY", result = message)
                navigationCallBacks.onExitFeature()
            },
        )
    }
}