package com.example.friendsremake.domain.usecase

import com.example.friendsremake.Friend
import com.example.friendsremake.data.DispatcherProvider
import com.example.friendsremake.domain.repository.FriendsRepository
import kotlinx.coroutines.flow.Flow

class GetFriendsUseCase(
    private val friendsRepository: FriendsRepository,
    dispatcherProvider: DispatcherProvider
) : UseCase<Unit, Flow<List<Friend>>>(dispatcherProvider) {
    override suspend fun execute(params: Unit): Flow<List<Friend>> {
        return friendsRepository.getFriends()
    }
}