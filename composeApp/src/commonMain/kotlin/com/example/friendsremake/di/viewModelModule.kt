package com.example.friendsremake.di

import com.example.friendsremake.ui.find_friends.FindFriendsViewModel
import org.koin.dsl.module

val viewModelModule = module {
    factory { FindFriendsViewModel(get(), get()) }
}