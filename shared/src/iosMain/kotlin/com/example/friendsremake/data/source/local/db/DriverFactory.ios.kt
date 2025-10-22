package com.example.friendsremake.data.source.local.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.example.friendsremake.FriendsDatabase

actual class DriverFactory {
    actual fun createDriver(): SqlDriver = NativeSqliteDriver(FriendsDatabase.Schema, "friends.db")
}