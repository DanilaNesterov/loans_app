package com.example.nesterovhomework.core_loans.data.mapper

import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_loans.data.remote.dto.LoanRequestDto
import javax.inject.Inject

class LoanRequestDtoMapper @Inject constructor() {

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