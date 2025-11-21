package com.example.nesterovhomework.core_loans.datasource

import com.example.nesterovhomework.core_loans.entity.LoanConditions
import com.example.nesterovhomework.core_loans.entity.LoanRequest
import com.example.nesterovhomework.core_auth.entity.Loan
import com.example.nesterovhomework.core_loans.mapper.LoanConditionsDtoMapper
import com.example.nesterovhomework.core_loans.mapper.LoanDtoMapper
import com.example.nesterovhomework.core_loans.mapper.LoanRequestDtoMapper
import com.example.nesterovhomework.core_network.api.LoanApiService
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
        return loanDtoMapper.toModel(loanDto)
    }

    override suspend fun getLoanById(id: Long): Loan {
        val loanDto = loanApiService.getLoanById(id)
        return loanDtoMapper.toModel(loanDto)
    }

    override suspend fun getLoanHistory(): List<Loan> {
        val loanListDto = loanApiService.getLoanHistory()
        return loanDtoMapper.toModelList(loanListDto)
    }

    override suspend fun getLoanConditions(): LoanConditions {
        val loanConditionsDto = loanApiService.getLoanConditions()
        return loanConditionsDtoMapper.toModel(loanConditionsDto)
    }
}