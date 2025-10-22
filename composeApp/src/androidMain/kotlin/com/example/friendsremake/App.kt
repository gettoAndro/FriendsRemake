package com.example.friendsremake

import android.app.Application
import com.example.friendsremake.di.androidModule
import com.example.friendsremake.di.androidVMModule
import com.example.friendsremake.di.apiModule
import com.example.friendsremake.di.databaseModule
import com.example.friendsremake.di.repositoryModule
import com.example.friendsremake.di.useCaseModule
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        Napier.base(DebugAntilog())
        startKoin {
            androidContext(applicationContext)
            modules(
                androidModule,
                apiModule,
                databaseModule,
                repositoryModule,
                useCaseModule,
                androidVMModule
            )
        }
    }
}