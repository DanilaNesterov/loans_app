package com.example.nesterovhomework.core_auth.data.mapper

import com.example.nesterovhomework.core_auth.domain.Auth
import com.example.nesterovhomework.core_auth.data.remote.dto.AuthRequestDto
import javax.inject.Inject

class AuthDtoMapper @Inject constructor() {

    fun toModel(authRequestDto: AuthRequestDto): Auth =
        Auth(
            name = authRequestDto.name,
            password = authRequestDto.password
        )

    fun toDto(auth: Auth): AuthRequestDto =
        AuthRequestDto(
            name = auth.name,
            password = auth.password
        )
}