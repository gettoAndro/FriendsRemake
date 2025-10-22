package com.example.friendsremake.di

import com.example.friendsremake.core.IosDispatcherProvider
import com.example.friendsremake.data.DispatcherProvider
import com.example.friendsremake.data.source.local.db.DriverFactory
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import org.koin.dsl.module

val iosModule = module {
    single<HttpClientEngine> { Darwin.create() }
    single<DispatcherProvider> { IosDispatcherProvider() }
    single<DriverFactory> { DriverFactory() }
}