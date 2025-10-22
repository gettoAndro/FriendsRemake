package com.example.friendsremake

import androidx.lifecycle.SavedStateHandle
import com.example.friendsremake.ui.common.CommonSavedStateHandle
import kotlinx.coroutines.flow.StateFlow
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer

class AndroidSavedStateHandle(private val savedStateHandle: SavedStateHandle): CommonSavedStateHandle {

    private val json = Json { encodeDefaults = true }

    override fun <State> get(key: String): State? {
        return savedStateHandle[key]
    }

    override fun <State> set(key: String, value: State) {
//        val jsonValue = json.encodeToString(value) TODO add implementation through KSerializer?
        savedStateHandle[key] = value
    }

    override fun <State> getStateFlow(key: String, initialValue: State): StateFlow<State> {
        return savedStateHandle.getStateFlow(key, initialValue)
    }

}