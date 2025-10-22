package com.example.friendsremake.data.mapper

import com.example.friendsremake.data.source.remote.response.UserDTO
import com.example.friendsremake.domain.model.User

fun UserDTO.toDomain() = User(
    id = login.uuid,
    name = "${name.first} ${name.last}",
    avatarThumb = picture.thumbnail,
    avatarLarge = picture.large
)