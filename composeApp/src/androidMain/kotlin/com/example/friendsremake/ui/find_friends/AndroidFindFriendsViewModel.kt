package com.example.friendsremake.ui.find_friends

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.friendsremake.AndroidSavedStateHandle
import com.example.friendsremake.domain.usecase.AddFriendUseCase
import com.example.friendsremake.domain.usecase.GetUsersUseCase

class AndroidFindFriendsViewModel(getUsersUseCase: GetUsersUseCase,
    addFriendUseCase: AddFriendUseCase,
    savedStateHandle: SavedStateHandle): ViewModel() {

        val vm = FindFriendsViewModel(
            getUsersUseCase = getUsersUseCase,
            addFriendUseCase = addFriendUseCase,
            savedStateHandle = AndroidSavedStateHandle(savedStateHandle)
    )
}