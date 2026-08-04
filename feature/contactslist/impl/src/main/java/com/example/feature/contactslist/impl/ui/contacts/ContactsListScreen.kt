package com.example.feature.contactslist.impl.ui.contacts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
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
internal fun ContactsListScreen(
    viewModel: ContactsViewModel = hiltViewModel(),
    listTitle: String,
    onNavigationEffect: (ContactsContract.Effect) -> Unit
) {

    EffectConsumer(viewModel.effect) { effect ->
        onNavigationEffect(effect)
    }

    ContactsListContent(
        listTitle = listTitle,
        onEvent = viewModel::setEvent
    )
}

@Composable
internal fun ContactsListContent(
    modifier: Modifier = Modifier,
    listTitle: String,
    onEvent: (ContactsContract.Event) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Gray)
    ) {
        Text(
            text = listTitle,
            fontSize = 30.sp,
            modifier = modifier.align(Alignment.CenterHorizontally),
        )

        LazyColumn(modifier = modifier.weight(1f)) {
            items(50) { index ->
                Text(
                    text = "item: $index",
                    modifier = Modifier
                        .padding(4.dp)
                        .clickable {
                            onEvent(ContactsContract.Event.OnContactItemClick(index))
                        }
                )
            }
        }
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(20.dp)
                .align(Alignment.CenterHorizontally),
            onClick = { onEvent(ContactsContract.Event.OnProfileButtonClick) }
        ) {
            Text(text = "Profile")
        }
    }

}

@Preview
@Composable
private fun ContactsListContentPrev() {
    ContactsListContent(listTitle = "Some title", onEvent = {})
}