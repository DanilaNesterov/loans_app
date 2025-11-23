package com.example.core_loans.data.repository

import com.example.core_loans.data.local.LoanLocalDataSource
import com.example.core_loans.data.remote.LoanRemoteDataSource
import com.example.core_loans.domain.model.Loan
import com.example.core_loans.domain.model.LoanConditions
import com.example.core_loans.domain.model.LoanRequest
import com.example.core_loans.domain.repository.LoanRepository
import com.example.core_network.networkmonitor.NetworkMonitor
import javax.inject.Inject

class LoanRepositoryImpl @Inject constructor(
    private val remoteDataSource: LoanRemoteDataSource,
    private val localDataSource: LoanLocalDataSource,
    private val networkMonitor: NetworkMonitor
) : LoanRepository {

    override suspend fun getLoansHistory(): List<Loan> =
        if (networkMonitor.isConnected()) {
            val loans = remoteDataSource.getLoanHistory()
            localDataSource.clearLoans()
            localDataSource.saveLoans(loans)
            loans
        } else {
            localDataSource.getLoans()
        }

    override suspend fun getLoanById(id: Long): Loan =
        if (networkMonitor.isConnected()) {
            val loan = remoteDataSource.getLoanById(id)
            localDataSource.saveLoan(loan)
            loan
        } else {
            localDataSource.getLoanById(id)
        }

    override suspend fun createLoanRequest(loanRequest: LoanRequest): Loan =
        remoteDataSource.createLoanRequest(loanRequest)

    override suspend fun getLoanConditions(): LoanConditions =
        remoteDataSource.getLoanConditions()
}