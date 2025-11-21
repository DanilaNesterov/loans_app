package com.example.nesterovhomework.core_loans.data.repository

import com.example.nesterovhomework.core_loans.data.remote.datasource.LoanRemoteDataSource
import com.example.nesterovhomework.core_loans.domain.model.Loan
import com.example.nesterovhomework.core_loans.domain.model.LoanConditions
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_loans.domain.repository.LoanRepository
import javax.inject.Inject

class LoanRepositoryImpl @Inject constructor(
    private val loanRemoteDataSource: LoanRemoteDataSource,
): LoanRepository {
    override suspend fun createLoanRequest(loanRequest: LoanRequest): Loan =
        loanRemoteDataSource.createLoanRequest(loanRequest)

    override suspend fun getLoansHistory(): List<Loan> =
        loanRemoteDataSource.getLoanHistory()

    override suspend fun getLoanById(id: Long): Loan =
        loanRemoteDataSource.getLoanById(id)

    override suspend fun getLoanConditions(): LoanConditions =
        loanRemoteDataSource.getLoanConditions()
}