package com.example.nesterovhomework.core_auth.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val name: String,
    val role: String
)