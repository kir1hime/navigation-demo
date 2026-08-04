package com.example.feature.contactslist.impl.ui.contact_details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
internal fun ContactDetailsScreen(
    viewModel: ContactDetailsViewModel = hiltViewModel(),
    index: Int,
    onNavigationEffect: (ContactDetailsContract.Effect) -> Unit
) {

    EffectConsumer(viewModel.effect) { effect ->
        onNavigationEffect(effect)
    }

    ContactDetailsContent(
        contactIndex = index,
        onEvent = viewModel::setEvent
    )
}

@Composable
internal fun ContactDetailsContent(
    modifier: Modifier = Modifier,
    contactIndex: Int,
    onEvent: (ContactDetailsContract.Event) -> Unit
) {

    Column(
        modifier = modifier.background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .weight(2f)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Contact with index: $contactIndex", fontSize = 30.sp)
        }
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(top = 20.dp)
                .weight(1f),
            onClick = { onEvent(ContactDetailsContract.Event.OnContactButtonClick) }
        ) {
            Text(text = "Contacts")
        }
    }
}

@Preview
@Composable
private fun ContactDetailsContentPrev() {
    ContactDetailsContent(onEvent = {}, contactIndex = 1)
}