package com.example.friendsremake.ui.find_friends

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import org.koin.androidx.compose.koinViewModel

actual fun createFindFriendsScreen(): Screen {
    return FindFriendsScreenAndroid()
}

class FindFriendsScreenAndroid(): Screen {
    @Composable
    override fun Content() {
        val viewModel = koinViewModel<AndroidFindFriendsViewModel>()
        FindFriendsScreenRoot(viewModel.vm)
    }
}