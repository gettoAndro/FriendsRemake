package com.example.friendsremake.core

import com.example.friendsremake.data.DispatcherProvider
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

class IosDispatcherProvider: DispatcherProvider {
    override val io: CoroutineDispatcher = Dispatchers.Default
}