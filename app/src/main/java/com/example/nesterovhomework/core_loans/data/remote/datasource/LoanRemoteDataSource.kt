package com.example.nesterovhomework.core_loans.data.remote.datasource

import com.example.nesterovhomework.core_loans.domain.model.LoanConditions
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_loans.domain.model.Loan
import com.example.nesterovhomework.core_loans.data.mapper.LoanConditionsDtoMapper
import com.example.nesterovhomework.core_loans.data.mapper.LoanDtoMapper
import com.example.nesterovhomework.core_loans.data.mapper.LoanRequestDtoMapper
import com.example.nesterovhomework.core_loans.data.remote.api.LoanApiService
import javax.inject.Inject

interface LoanRemoteDataSource {

    suspend fun createLoanRequest(loanRequest: LoanRequest): Loan

    suspend fun getLoanById(id: Long): Loan

    suspend fun getLoanHistory(): List<Loan>

    suspend fun getLoanConditions(): LoanConditions
}

class LoanRemoteDataSourceImpl @Inject constructor(
    private val loanApiService: LoanApiService,
    private val loanConditionsDtoMapper: LoanConditionsDtoMapper,
    private val loanDtoMapper: LoanDtoMapper,
    private val loanRequestDtoMapper: LoanRequestDtoMapper
) : LoanRemoteDataSource {

    override suspend fun createLoanRequest(loanRequest: LoanRequest): Loan {
        val loanRequestDto = loanRequestDtoMapper.toDto(loanRequest)
        val loanDto = loanApiService.createLoanRequest(loanRequestDto)
        return loanDtoMapper.fromDto(loanDto)
    }

    override suspend fun getLoanById(id: Long): Loan {
        val loanDto = loanApiService.getLoanById(id)
        return loanDtoMapper.fromDto(loanDto)
    }

    override suspend fun getLoanHistory(): List<Loan> {
        val loanListDto = loanApiService.getLoanHistory()
        return loanDtoMapper.toModelList(loanListDto)
    }

    override suspend fun getLoanConditions(): LoanConditions {
        val loanConditionsDto = loanApiService.getLoanConditions()
        return loanConditionsDtoMapper.fromDto(loanConditionsDto)
    }
}