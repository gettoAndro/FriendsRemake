package com.example.friendsremake.domain.repository

import com.example.friendsremake.Friend
import com.example.friendsremake.data.source.remote.NetworkResult
import com.example.friendsremake.data.source.remote.response.GetUsersResponse
import com.example.friendsremake.domain.model.User
import kotlinx.coroutines.flow.Flow

interface FriendsRepository {
    suspend fun getUsers(page: Int, results: Int = 15): NetworkResult<List<User>>
    suspend fun addFriend(user: User)

    suspend fun getFriends(): Flow<List<Friend>>
    suspend fun removeFriend(id: String)
}