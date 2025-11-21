package com.example.nesterovhomework.core_loans.usecase

import com.example.nesterovhomework.core_loans.repository.LoanRepository
import javax.inject.Inject

class GetLoansHistoryUseCase @Inject constructor(
    private val repository: LoanRepository
) {
    suspend operator fun invoke() = repository.getLoansHistory()
}