package com.example.friendsremake.ui

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.example.friendsremake.domain.usecase.GetFriendsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(private val getFriendsUseCase: GetFriendsUseCase): ScreenModel {

    private val _state = MutableStateFlow(MainState())
    val state = _state.asStateFlow()

    init {

    }

    private fun getFriends() {
        screenModelScope.launch {
        }
    }

}