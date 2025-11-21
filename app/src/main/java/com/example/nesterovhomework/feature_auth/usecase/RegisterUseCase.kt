package com.example.nesterovhomework.feature_auth.usecase

import com.example.nesterovhomework.core_auth.entity.Auth
import com.example.nesterovhomework.core_auth.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(auth: Auth) = repository.register(auth)
}