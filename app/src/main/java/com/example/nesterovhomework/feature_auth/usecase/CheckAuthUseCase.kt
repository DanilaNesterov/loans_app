package com.example.nesterovhomework.feature_auth.usecase

import com.example.nesterovhomework.core_auth.repository.AuthRepository
import javax.inject.Inject

class CheckAuthUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke() = repository.isAuthenticated()
}