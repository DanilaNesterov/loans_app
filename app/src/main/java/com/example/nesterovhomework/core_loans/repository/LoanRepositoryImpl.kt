package com.example.nesterovhomework.core_loans.repository

import com.example.nesterovhomework.core_loans.entity.LoanConditions
import com.example.nesterovhomework.core_loans.entity.LoanRequest
import com.example.nesterovhomework.core_auth.entity.Loan
import com.example.nesterovhomework.core_loans.datasource.LoanRemoteDataSource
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