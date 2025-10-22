package com.example.friendsremake

import com.example.friendsremake.di.apiModule
import com.example.friendsremake.di.databaseModule
import com.example.friendsremake.di.iosModule
import com.example.friendsremake.di.repositoryModule
import com.example.friendsremake.di.useCaseModule
import com.example.friendsremake.di.viewModelModule
import org.koin.core.context.startKoin

fun initKoinForIOS() =
    startKoin {
        modules(
            iosModule,
            apiModule,
            databaseModule,
            repositoryModule,
            useCaseModule,
            viewModelModule
        )
    }