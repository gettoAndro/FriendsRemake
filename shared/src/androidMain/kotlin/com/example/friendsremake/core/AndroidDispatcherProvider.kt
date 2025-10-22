package com.example.friendsremake.core

import com.example.friendsremake.data.DispatcherProvider
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.serialization.json.Json

class AndroidDispatcherProvider: DispatcherProvider {
    override val io: CoroutineDispatcher = Dispatchers.IO
}