package com.example.friendsremake.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.friendsremake.Friend
import com.example.friendsremake.FriendsDatabase
import com.example.friendsremake.data.mapper.toDomain
import com.example.friendsremake.data.source.remote.Api
import com.example.friendsremake.data.source.remote.NetworkResult
import com.example.friendsremake.data.source.remote.safeApiCall
import com.example.friendsremake.domain.model.User
import com.example.friendsremake.domain.repository.FriendsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow

class FriendsRepositoryImpl(private val api: Api, private val database: FriendsDatabase) :
    FriendsRepository {
    override suspend fun getUsers(page: Int, results: Int): NetworkResult<List<User>> =
        safeApiCall {
            api.getUsers(page, results).results.map { it.toDomain() }
        }

    override suspend fun addFriend(user: User) {
        database.friendQueries.insertFriend(
            id = user.id,
            name = user.name,
            avatar = user.avatarThumb
        )
    }

    override suspend fun getFriends(): Flow<List<Friend>> {
        return database.friendQueries.getAllFriends().asFlow().mapToList(Dispatchers.IO)
    }

    override suspend fun removeFriend(id: String) {
        database.friendQueries.deleteFriend(id)
    }
}