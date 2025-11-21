package com.example.nesterovhomework.core_loans.repository

import com.example.nesterovhomework.core_loans.entity.LoanConditions
import com.example.nesterovhomework.core_loans.entity.LoanRequest
import com.example.nesterovhomework.core_auth.entity.Loan

interface LoanRepository {

    suspend fun createLoanRequest(loanRequest: LoanRequest): Loan

    suspend fun getLoansHistory(): List<Loan>

    suspend fun getLoanById(id: Long): Loan

    suspend fun getLoanConditions(): LoanConditions
}