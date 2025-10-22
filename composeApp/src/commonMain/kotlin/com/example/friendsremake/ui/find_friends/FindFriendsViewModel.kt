package com.example.friendsremake.ui.find_friends

import cafe.adriel.voyager.core.model.screenModelScope
import com.example.friendsremake.data.source.remote.NetworkResult
import com.example.friendsremake.domain.model.User
import com.example.friendsremake.domain.usecase.AddFriendUseCase
import com.example.friendsremake.domain.usecase.GetUsersUseCase
import com.example.friendsremake.ui.common.CommonSavedStateHandle
import com.example.friendsremake.ui.common.ViewModelWithState
import kotlinx.coroutines.launch

class FindFriendsViewModel(
    private val getUsersUseCase: GetUsersUseCase,
    private val addFriendUseCase: AddFriendUseCase,
    savedStateHandle: CommonSavedStateHandle? = null
) : ViewModelWithState<FindFriendsState>(initialState = FindFriendsState(), savedStateHandle = savedStateHandle) {

    init {
        getUsers()
    }

    fun onAction(action: FindFriendsAction) {
        when(action) {
            FindFriendsAction.OnNextUsersPage -> nextUsersPage()
        }
    }

    private fun getUsers(page: Int = 0) {
        if (currentState.isLoading) return

        screenModelScope.launch {
            setState { copy(isLoading = true) }
            getUsersUseCase(params = page).also { result ->
                when (result) {
                    is NetworkResult.Success -> {
                        setState { copy(users = state.value.users + result.data, page = page) }
                    }

                    is NetworkResult.Error -> {}
                }
            }
            setState { copy(isLoading = false) }
        }
    }

    private fun nextUsersPage() {
        getUsers(currentState.page + 1)
    }

    fun addFriend(user: User) {
        screenModelScope.launch {
            addFriendUseCase(user)
        }
    }

}