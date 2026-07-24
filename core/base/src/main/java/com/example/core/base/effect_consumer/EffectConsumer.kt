package com.example.core.base.effect_consumer

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.withContext

@Composable
fun <T> EffectConsumer(channel: ReceiveChannel<T>, block: (T)-> Unit) {
    val blockState = rememberUpdatedState(block)
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(Unit) {
        withContext(Dispatchers.Main.immediate){
            lifecycleOwner.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                for (effect in channel) {
                    blockState.value(effect)
                }
            }
        }
    }

}