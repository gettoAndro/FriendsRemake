package com.example.friendsremake.data.source.local.db

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.friendsremake.FriendsDatabase

actual class DriverFactory(private val context: Context) {
    actual fun createDriver():SqlDriver =
        AndroidSqliteDriver(FriendsDatabase.Schema, context, "friends.db")
}