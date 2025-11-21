package com.example.nesterovhomework.feature_home.usecase

import com.example.nesterovhomework.core_loans.domain.repository.LoanRepository
import javax.inject.Inject

class GetLoanConditionsUseCase @Inject constructor(
    private val repository: LoanRepository
) {
    suspend operator fun invoke() = repository.getLoanConditions()
}