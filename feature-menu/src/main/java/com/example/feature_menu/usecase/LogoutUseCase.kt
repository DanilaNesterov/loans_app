package com.example.feature_menu.usecase

import com.example.core_auth.domain.AuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val repository: AuthRepository
){
    suspend operator fun invoke() = repository.logout()
}