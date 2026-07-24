package com.example.core.base.base_view_model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch

interface ViewEvent
interface ViewState
interface ViewEffect

abstract class BaseViewModel<UIEvent : ViewEvent, UIState : ViewState, UIEffect : ViewEffect> :
    ViewModel() {
    abstract fun initState(): UIState
    protected abstract fun handleEvent(event: UIEvent)

    private val initialState by lazy { initState() }

    private val _state: MutableState<UIState> = mutableStateOf(initialState)
    val state: State<UIState> = _state

    private val _event: MutableSharedFlow<UIEvent> = MutableSharedFlow()
    val event: SharedFlow<UIEvent> = _event

    private val _effect = Channel<UIEffect>()
    val effect: ReceiveChannel<UIEffect> = _effect

    init {
        subscribeToEvents()
    }

    private fun subscribeToEvents() {
        viewModelScope.launch {
            event.collect {
                handleEvent(it)
            }
        }
    }

    fun setEvent(event: UIEvent) {
        viewModelScope.launch { _event.emit(event) }
    }

    protected fun setState(reducer: UIState.() -> UIState) {
        val newState = state.value.reducer()
        _state.value = newState
    }

    protected fun setEffect(builder: () -> UIEffect) {
        val newEffect = builder()
        viewModelScope.launch { _effect.send(newEffect) }
    }
}