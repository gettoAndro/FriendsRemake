package com.example.friendsremake.ui.find_friends

import com.example.friendsremake.domain.model.User
import kotlinx.serialization.Serializable

@Serializable
data class FindFriendsState(
    val users: List<User> = emptyList(),
    val page: Int = 0,
    val isLoading: Boolean = false
)
