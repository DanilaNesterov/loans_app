package com.example.nesterovhomework.core_auth.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequestDto(
    val name: String,
    val password: String
)
