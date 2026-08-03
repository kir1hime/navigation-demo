package com.example.multimodulenavigationdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.result.rememberResultEventBusNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.runtime.result.LocalResultEventBus
import androidx.navigation3.ui.NavDisplay
import com.example.feature.contactslist.api.external_key.ContactsListFeatureKey
import com.example.feature.contactslist.impl.navigation.ContactsListNavigationCallBacks
import com.example.feature.contactslist.impl.navigation.contactsListFeatureEntryBuilder
import com.example.feature.profile.api.external_key.ProfileFeatureKey
import com.example.feature.profile.impl.navigation.ProfileNavigationCallBacks
import com.example.feature.profile.impl.navigation.profileFeatureEntryBuilder
import com.example.multimodulenavigationdemo.ui.theme.MultiModuleNavigationDemoTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiModuleNavigationDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    App(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun App(modifier: Modifier = Modifier) {

    val backStack = rememberNavBackStack(
        ProfileFeatureKey("John", "Smith")
    )
    BackHandler(enabled = backStack.size <= 1) {

    }

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
            rememberResultEventBusNavEntryDecorator()
        ),
        entryProvider = entryProvider {

            profileFeatureEntryBuilder(
                navigationCallBacks = object : ProfileNavigationCallBacks {

                    override fun onExitFeature() {
                        backStack.removeLastOrNull()
                    }

                    override fun navigateToContactsFeature(title: String) {
                        backStack.add(ContactsListFeatureKey(contactsListTitle = title))
                    }

                })
            contactsListFeatureEntryBuilder(navigationCallBacks = object :
                ContactsListNavigationCallBacks {
                val resultBus = LocalResultEventBus.current
                override fun onExitFeature(backMessage: String) {
                    resultBus.sendResult(result = backMessage)
                    backStack.removeLastOrNull()
                }
            })
        }
    )

}


