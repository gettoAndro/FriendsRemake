package com.example.friendsremake.ui.common

import cafe.adriel.voyager.core.model.ScreenModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

open class ViewModelWithState<State>(
    initialState: State
) : ScreenModel {
    protected var currentState: State
        set(value) {
            _state.value = value
        }
        get() {
            return state.value
        }

    private val _state = MutableStateFlow(initialState)
    val state = _state.asStateFlow()

    protected inline fun setState(reducer: State.() -> State) {
        currentState = currentState.reducer()
    }

}