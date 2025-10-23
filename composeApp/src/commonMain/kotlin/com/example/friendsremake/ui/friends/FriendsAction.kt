package com.example.friendsremake.ui.friends

sealed interface FriendsAction {
    data class OnRemoveFriend(val id: String): FriendsAction
}