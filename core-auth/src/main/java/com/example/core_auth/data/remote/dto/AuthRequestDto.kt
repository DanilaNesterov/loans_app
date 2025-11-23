package com.example.core_auth.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequestDto(
    val name: String,
    val password: String
)
