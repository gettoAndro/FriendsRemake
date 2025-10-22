package com.example.friendsremake.di

import com.example.friendsremake.core.AndroidDispatcherProvider
import com.example.friendsremake.data.DispatcherProvider
import com.example.friendsremake.data.source.local.db.DriverFactory
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidModule = module {
    single<HttpClientEngine> { OkHttp.create() }
    single<DispatcherProvider> { AndroidDispatcherProvider() }
    single<DriverFactory> { DriverFactory(androidContext()) }
}