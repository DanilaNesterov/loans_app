package com.example.feature_auth.usecase

import com.example.core_auth.domain.Auth
import com.example.core_auth.domain.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(auth: Auth) = repository.login(auth)
}