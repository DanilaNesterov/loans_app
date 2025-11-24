package com.example.core_auth.data.mapper

import com.example.core_auth.data.remote.dto.AuthRequestDto
import com.example.core_auth.domain.Auth
import javax.inject.Inject

class AuthDtoMapper @Inject constructor() {

    fun toDto(auth: Auth): AuthRequestDto =
        AuthRequestDto(
            name = auth.name,
            password = auth.password
        )
}