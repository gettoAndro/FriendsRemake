package com.example.friendsremake.ui.friends

import cafe.adriel.voyager.core.model.screenModelScope
import com.example.friendsremake.domain.usecase.GetFriendsUseCase
import com.example.friendsremake.domain.usecase.RemoveFriendUseCase
import com.example.friendsremake.ui.common.ViewModelWithState
import kotlinx.coroutines.launch

class FriendsViewModel(private val getFriendsUseCase: GetFriendsUseCase,
    private val removeFriendUseCase: RemoveFriendUseCase) :
    ViewModelWithState<FriendsState>(initialState = FriendsState()) {

    init {
        getFriends()
    }

    fun onAction(action: FriendsAction) {
        when(action) {
            is FriendsAction.OnRemoveFriend -> removeFriend(action.id)
        }
    }

    private fun getFriends() {
        screenModelScope.launch {
           val friendsFlow = getFriendsUseCase()
            friendsFlow.collect {
                setState { copy(friends = it) }
            }
        }
    }

    private fun removeFriend(id: String) {
        screenModelScope.launch {
            removeFriendUseCase(id)
        }
    }

}