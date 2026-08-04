package com.example.feature.profile.impl.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.core.base.effect_consumer.EffectConsumer


@Composable
internal fun ProfileScreen(
    messageState: State<String?>,
    firstName: String,
    lastName: String,
    viewModel: ProfileViewModel = hiltViewModel<ProfileViewModel, ProfileViewModel.Factory>(
        creationCallback = { factory -> factory.create(firstName, lastName) }
    ),
    onEffect: (ProfileContract.Effect) -> Unit
) {

    val message = messageState.value

    LaunchedEffect(message) {
        if (!message.isNullOrBlank()) {
            viewModel.setEvent((ProfileContract.Event.OnShowToast(message)))
        }
    }
    EffectConsumer(viewModel.effect) { effect ->
        onEffect(effect)
    }

    ProfileContent(
        firstName = firstName,
        lastName = lastName,
        onEvent = viewModel::setEvent
    )

}

@Composable
internal fun ProfileContent(
    modifier: Modifier = Modifier,
    firstName: String,
    lastName: String,
    onEvent: (ProfileContract.Event) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.LightGray),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "First name: $firstName\nLast name: $lastName", fontSize = 30.sp)
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(top = 20.dp),
            onClick = { onEvent(ProfileContract.Event.OnEditProfileButtonClick) }
        ) {
            Text(text = "Edit Profile")
        }
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(top = 20.dp),
            onClick = { onEvent(ProfileContract.Event.OnContactsButtonClick) }
        ) {
            Text(text = "Contacts ")
        }
    }
}

@Preview
@Composable
private fun PreviewProfileScreen() {
    ProfileContent(
        modifier = Modifier,
        firstName = "Name",
        lastName = "Last name",
        onEvent = {})

}