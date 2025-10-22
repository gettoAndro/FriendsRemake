package com.example.friendsremake.ui.common

import kotlinx.coroutines.flow.StateFlow

interface CommonSavedStateHandle {
    fun <State> get(key: String): State?
    fun <State> set(key: String, value: State)
    fun <State> getStateFlow(key: String, initialValue: State): StateFlow<State>
}