package com.example.friendsremake.data.source.remote.response

import kotlinx.serialization.Serializable

@Serializable
data class GetUsersResponse(
    val results: List<UserDTO>
)

@Serializable
data class UserDTO(
    val gender: String,
    val name: NameDTO,
    val email: String,
    val picture: PictureDTO,
    val nat: String,
    val dob: DateOfBirthDTO,
    val login: LoginDTO
)
@Serializable
data class NameDTO(
    val title: String,
    val first: String,
    val last: String
)

@Serializable
data class DateOfBirthDTO(
    val date: String,
    val age: Int
)
@Serializable
data class PictureDTO(
    val large: String,
    val medium: String,
    val thumbnail: String
)

@Serializable
data class LoginDTO(
    val uuid: String
)
