package com.example.nesterovhomework.core_loans.mapper

import com.example.nesterovhomework.core_loans.entity.LoanRequest
import com.example.nesterovhomework.core_network.dto.LoanRequestDto
import javax.inject.Inject

class LoanRequestDtoMapper @Inject constructor() {

    fun toModel(loanRequestDto: LoanRequestDto) =
        LoanRequest(
            firstName = loanRequestDto.firstName,
            lastName = loanRequestDto.lastName,
            phoneNumber = loanRequestDto.phoneNumber,
            amount = loanRequestDto.amount,
            percent = loanRequestDto.percent,
            period = loanRequestDto.period
        )

    fun toDto(loanRequest: LoanRequest) =
        LoanRequestDto(
            firstName = loanRequest.firstName,
            lastName = loanRequest.lastName,
            phoneNumber = loanRequest.phoneNumber,
            amount = loanRequest.amount,
            percent = loanRequest.percent,
            period = loanRequest.period
        )
}