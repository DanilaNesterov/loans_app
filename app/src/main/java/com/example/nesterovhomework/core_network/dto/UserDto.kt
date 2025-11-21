package com.example.nesterovhomework.core_network.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val name: String,
    val role: String
)