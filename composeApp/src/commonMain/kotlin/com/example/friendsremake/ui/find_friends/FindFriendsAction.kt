package com.example.friendsremake.ui.find_friends

sealed interface FindFriendsAction {
    data object OnNextUsersPage: FindFriendsAction
}