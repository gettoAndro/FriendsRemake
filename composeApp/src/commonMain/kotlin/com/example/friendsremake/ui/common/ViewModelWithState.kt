package com.example.friendsremake.ui.common

import cafe.adriel.voyager.core.model.ScreenModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

open class ViewModelWithState<State>(
    initialState: State,
    private val savedStateHandle: CommonSavedStateHandle? = null,
    private val stateKey: String = "state"
): ScreenModel {
    protected var currentState: State
        set(value) {
            if (savedStateHandle == null) {
                _state.value = value
            } else {
                savedStateHandle.set(stateKey, value)
            }
        }
        get() {
            return savedStateHandle?.get(stateKey) ?: state.value
        }

    private val _state = MutableStateFlow(initialState)
    val state = savedStateHandle?.getStateFlow(stateKey, initialState) ?: _state.asStateFlow()

    protected inline fun setState(reducer: State.() -> State) {
        currentState = currentState.reducer()
    }

}