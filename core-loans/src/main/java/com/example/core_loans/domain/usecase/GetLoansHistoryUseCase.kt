package com.example.core_loans.domain.usecase

import com.example.core_loans.domain.repository.LoanRepository
import javax.inject.Inject

class GetLoansHistoryUseCase @Inject constructor(
    private val repository: LoanRepository
) {
    suspend operator fun invoke() = repository.getLoansHistory()
}