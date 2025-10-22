package com.example.friendsremake.domain.usecase

import com.example.friendsremake.data.DispatcherProvider
import com.example.friendsremake.data.source.remote.NetworkResult
import com.example.friendsremake.domain.model.User
import com.example.friendsremake.domain.repository.FriendsRepository

class GetUsersUseCase(private val repository: FriendsRepository, dispatcherProvider: DispatcherProvider): UseCase<Int, NetworkResult<List<User>>>(dispatcherProvider) {
    override suspend fun execute(params: Int): NetworkResult<List<User>> {
        return repository.getUsers(params)
    }
}