package com.example.friendsremake.di

import com.example.friendsremake.FriendsDatabase
import com.example.friendsremake.data.source.local.db.DriverFactory
import org.koin.dsl.module

val databaseModule = module {
    single { FriendsDatabase(get<DriverFactory>().createDriver()) }
}