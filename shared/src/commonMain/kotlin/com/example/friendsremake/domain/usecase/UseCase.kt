package com.example.friendsremake.domain.usecase

import com.example.friendsremake.data.DispatcherProvider
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

abstract class UseCase<in Params, out Result>(private val dispatcherProvider: DispatcherProvider) {

    private val dispatcher: CoroutineDispatcher = dispatcherProvider.io

    suspend operator fun invoke(params: Params): Result {
        return withContext(dispatcher) {
            execute(params)
        }
    }

    abstract suspend fun execute(params: Params): Result

}