package com.example.friendsremake.domain.usecase

import com.example.friendsremake.data.DispatcherProvider
import com.example.friendsremake.domain.model.User
import com.example.friendsremake.domain.repository.FriendsRepository

class AddFriendUseCase(
    private val friendsRepository: FriendsRepository,
    dispatcherProvider: DispatcherProvider
) : UseCase<User, Unit>(dispatcherProvider) {
    override suspend fun execute(params: User) {
        friendsRepository.addFriend(params)
    }
}