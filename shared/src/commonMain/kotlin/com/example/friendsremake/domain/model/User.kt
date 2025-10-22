package com.example.friendsremake.domain.model

import kotlinx.serialization.Serializable


@Serializable
data class User(
    val id: String,
    val name: String,
    val avatarThumb: String,
    val avatarLarge: String
)
