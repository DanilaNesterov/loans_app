package com.example.nesterovhomework.feature_loan_details.usecase

import com.example.nesterovhomework.core_loans.domain.repository.LoanRepository
import javax.inject.Inject

class GetLoanByIdUseCase @Inject constructor(
    private val repository: LoanRepository
) {
    suspend operator fun invoke(id: Long) = repository.getLoanById(id)
}