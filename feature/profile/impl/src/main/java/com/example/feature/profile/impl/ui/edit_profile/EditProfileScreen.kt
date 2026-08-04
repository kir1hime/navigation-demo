package com.example.feature.profile.impl.ui.edit_profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.core.base.effect_consumer.EffectConsumer


@Composable
internal fun EditProfileScreen(
    viewModel: EditProfileViewModel = hiltViewModel(),
    firstName: String,
    lastName: String,
    onNavigateEffect: (EditProfileContract.Effect) -> Unit
) {

    EffectConsumer(viewModel.effect) { effect ->
        onNavigateEffect(effect)
    }
    EditProfileContent(
        firstName = firstName,
        lastName = lastName,
        onEvent = viewModel::setEvent
    )

}

@Composable
internal fun EditProfileContent(
    modifier: Modifier = Modifier,
    firstName: String,
    lastName: String,
    onEvent: (EditProfileContract.Event) -> Unit
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Edit profile",
            fontSize = 40.sp,
        )
        Text(text = "First name: $firstName\nLast name: $lastName", fontSize = 30.sp)
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(top = 20.dp),
            onClick = { onEvent(EditProfileContract.Event.OnProfileButtonClick) }
        ) {
            Text(text = "Profile")
        }
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(top = 20.dp),
            onClick = { onEvent(EditProfileContract.Event.OnContactsButtonClick) }
        ) {
            Text(text = "Contacts")
        }
    }

}

@Preview
@Composable
private fun EditProfileContentPrev() {
    EditProfileContent(firstName = "Name", lastName = "Last name", onEvent = {})

}