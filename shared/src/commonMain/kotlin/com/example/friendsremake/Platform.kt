package com.example.friendsremake

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform