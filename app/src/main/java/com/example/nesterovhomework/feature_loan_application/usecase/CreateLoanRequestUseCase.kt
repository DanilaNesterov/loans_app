package com.example.nesterovhomework.feature_loan_application.usecase

import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_loans.domain.repository.LoanRepository
import javax.inject.Inject

class CreateLoanRequestUseCase @Inject constructor(
    private val repository: LoanRepository
) {
    suspend operator fun invoke(loanRequest: LoanRequest) =
        repository.createLoanRequest(loanRequest)
}