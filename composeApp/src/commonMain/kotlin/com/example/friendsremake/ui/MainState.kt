package com.example.friendsremake.ui

import com.example.friendsremake.Friend

data class MainState(
    val friends: List<Friend> = emptyList()
)
