package com.example.friendsremake.domain.usecase

import com.example.friendsremake.data.DispatcherProvider
import com.example.friendsremake.domain.repository.FriendsRepository

class RemoveFriendUseCase(
    private val friendsRepository: FriendsRepository,
    dispatcherProvider: DispatcherProvider): UseCase<String, Unit>(dispatcherProvider) {
    override suspend fun execute(params: String) {
        friendsRepository.removeFriend(id = params)
    }
}