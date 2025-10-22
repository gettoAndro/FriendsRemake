package com.example.friendsremake.data

import kotlinx.coroutines.CoroutineDispatcher

interface DispatcherProvider {
    /**
     * Intended for blocking I/O operations (DB, Network).
     * - On Android: uses Dispatchers.IO
     * - On iOS: fallback to Dispatchers.Default
     */
    val io: CoroutineDispatcher
}