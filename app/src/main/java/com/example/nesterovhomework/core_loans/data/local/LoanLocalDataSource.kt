package com.example.nesterovhomework.core_loans.data.local

import com.example.nesterovhomework.core_loans.data.mapper.LoanEntityMapper
import com.example.nesterovhomework.core_loans.domain.model.Loan
import javax.inject.Inject

interface LoanLocalDataSource {

    suspend fun getLoanById(id: Long): Loan

    suspend fun getLoans(): List<Loan>

    suspend fun saveLoans(loans: List<Loan>)

    suspend fun saveLoan(loan: Loan)

    suspend fun clearLoans()
}

class LoanLocalDataSourceImpl @Inject constructor(
    private val loanDao: LoanDao,
    private val loanEntityMapper: LoanEntityMapper
) : LoanLocalDataSource {

    override suspend fun getLoanById(id: Long): Loan =
        loanEntityMapper.fromEntity(loanDao.getLoanById(id))


    override suspend fun getLoans(): List<Loan> =
        loanEntityMapper.fromEntities(loanDao.getLoans())

    override suspend fun saveLoans(loans: List<Loan>) =
        loanDao.insertLoans(loanEntityMapper.toEntities(loans))

    override suspend fun saveLoan(loan: Loan) =
        loanDao.insertLoan(loanEntityMapper.toEntity(loan))

    override suspend fun clearLoans() = loanDao.deleteAllLoans()
}