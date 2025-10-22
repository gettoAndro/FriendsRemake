package com.example.friendsremake.di

import com.example.friendsremake.data.source.remote.Api
import com.example.friendsremake.data.source.remote.ApiImpl
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.URLBuilder
import io.ktor.http.takeFrom
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val apiModule = module {
    single {
        HttpClient(get()) {
            install(HttpTimeout) {
                requestTimeoutMillis = 30_000
                connectTimeoutMillis = 10_000
            }

            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    coerceInputValues = true
                })
            }

            install(Logging) {
                logger = object: Logger {
                    override fun log(message: String) {
                        Napier.v(message = message)
                    }
                }
                level = LogLevel.BODY
            }

            defaultRequest {
                url {
                    takeFrom(URLBuilder("https://randomuser.me/"))
                }
            }
        }
    }

    single<Api> { ApiImpl(get()) }
}