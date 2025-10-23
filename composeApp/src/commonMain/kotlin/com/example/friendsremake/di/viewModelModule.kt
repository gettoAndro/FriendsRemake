package com.example.friendsremake.di

import com.example.friendsremake.ui.friends.FriendsViewModel
import com.example.friendsremake.ui.find_friends.FindFriendsViewModel
import org.koin.dsl.module

val viewModelModule = module {
    factory { FriendsViewModel(get(), get()) }
    factory { FindFriendsViewModel(get(), get(), get()) }
}