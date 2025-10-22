package com.example.friendsremake.di

import com.example.friendsremake.ui.find_friends.AndroidFindFriendsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val androidVMModule = module {
    viewModel {
        AndroidFindFriendsViewModel(get(), get(), get())
    }
}