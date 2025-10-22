package com.example.friendsremake.di

import com.example.friendsremake.data.repository.FriendsRepositoryImpl
import com.example.friendsremake.domain.repository.FriendsRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<FriendsRepository> { FriendsRepositoryImpl(get(), get()) }
}