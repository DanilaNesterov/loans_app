package com.example.feature_home.usecase

import com.example.core_loans.domain.repository.LoanRepository
import javax.inject.Inject

class GetLoanConditionsUseCase @Inject constructor(
    private val repository: LoanRepository
) {
    suspend operator fun invoke() = repository.getLoanConditions()
}