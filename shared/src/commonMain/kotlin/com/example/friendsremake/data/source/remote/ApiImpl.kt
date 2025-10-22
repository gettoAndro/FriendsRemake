package com.example.friendsremake.data.source.remote

import com.example.friendsremake.data.source.remote.response.GetUsersResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ApiImpl(private val client: HttpClient): Api {
    override suspend fun getUsers(page: Int, results: Int): GetUsersResponse =
        client.get("api"){
            parameter("page", page)
            parameter("results", results)
        }.body()
}