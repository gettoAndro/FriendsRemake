package com.example.friendsremake.data.source.local.db

import app.cash.sqldelight.db.SqlDriver
import com.example.friendsremake.FriendsDatabase

expect class DriverFactory {
    fun createDriver(): SqlDriver
}

fun createDatabase(driverFactory: DriverFactory): FriendsDatabase {
    val driver = driverFactory.createDriver()
    return FriendsDatabase(driver)
}