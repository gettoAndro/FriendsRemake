package com.example.friendsremake.domain.usecase

import com.example.friendsremake.data.DispatcherProvider
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

abstract class NoParamUseCase<Result>(private val dispatcherProvider: DispatcherProvider) {

    private val dispatcher: CoroutineDispatcher = dispatcherProvider.io

    suspend operator fun invoke(): Result {
        return withContext(dispatcher) {
            execute()
        }
    }

    abstract suspend fun execute(): Result

}