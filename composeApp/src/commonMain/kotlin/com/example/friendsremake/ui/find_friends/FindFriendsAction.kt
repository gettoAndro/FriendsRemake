package com.example.friendsremake.ui.find_friends

import com.example.friendsremake.domain.model.User

sealed interface FindFriendsAction {
    data object OnNextUsersPage: FindFriendsAction
    data class OnAddFriend(val user: User): FindFriendsAction
    data class OnRemoveFriend(val user: User): FindFriendsAction
}