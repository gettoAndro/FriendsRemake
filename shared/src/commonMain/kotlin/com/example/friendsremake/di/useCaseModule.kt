package com.example.friendsremake.di

import com.example.friendsremake.domain.usecase.AddFriendUseCase
import com.example.friendsremake.domain.usecase.GetFriendsUseCase
import com.example.friendsremake.domain.usecase.GetUsersUseCase
import com.example.friendsremake.domain.usecase.RemoveFriendUseCase
import org.koin.dsl.module

val useCaseModule = module {
    factory { GetUsersUseCase(get(), get()) }
    factory { AddFriendUseCase(get(), get()) }
    factory { GetFriendsUseCase(get(), get()) }
    factory { RemoveFriendUseCase(get(), get()) }
}