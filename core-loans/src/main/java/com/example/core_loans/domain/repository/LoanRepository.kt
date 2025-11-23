package com.example.core_loans.domain.repository

import com.example.core_loans.domain.model.Loan
import com.example.core_loans.domain.model.LoanConditions
import com.example.core_loans.domain.model.LoanRequest

interface LoanRepository {

    suspend fun createLoanRequest(loanRequest: LoanRequest): Loan

    suspend fun getLoansHistory(): List<Loan>

    suspend fun getLoanById(id: Long): Loan

    suspend fun getLoanConditions(): LoanConditions
}