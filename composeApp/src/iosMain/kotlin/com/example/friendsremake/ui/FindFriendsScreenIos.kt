package com.example.friendsremake.ui

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import com.example.friendsremake.ui.find_friends.FindFriendsScreenRoot
import com.example.friendsremake.ui.find_friends.FindFriendsViewModel

actual fun createFindFriendsScreen(): Screen {
    return FindFriendsScreenIos()
}

class FindFriendsScreenIos : Screen {
    @Composable
    override fun Content() {
        val viewModel = getScreenModel<FindFriendsViewModel>()
        FindFriendsScreenRoot(viewModel)
    }
}