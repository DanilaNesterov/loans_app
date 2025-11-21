package com.example.nesterovhomework.core_auth.mapper

import com.example.nesterovhomework.core_auth.entity.Auth
import com.example.nesterovhomework.core_network.dto.AuthRequestDto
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