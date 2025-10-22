package com.example.friendsremake.data.source.remote

import com.example.friendsremake.data.source.remote.response.GetUsersResponse

interface Api {
    suspend fun getUsers(page: Int, results: Int): GetUsersResponse
}