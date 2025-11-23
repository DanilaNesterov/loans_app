package com.example.core_loans.data.mapper

import com.example.core_loans.data.remote.LoanRequestDto
import com.example.core_loans.domain.model.LoanRequest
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