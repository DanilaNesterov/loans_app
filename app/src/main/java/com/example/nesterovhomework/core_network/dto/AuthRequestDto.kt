package com.example.nesterovhomework.core_network.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequestDto(
    val name: String,
    val password: String
)
