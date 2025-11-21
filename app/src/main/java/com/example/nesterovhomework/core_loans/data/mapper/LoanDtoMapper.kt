package com.example.nesterovhomework.core_loans.data.mapper

import com.example.nesterovhomework.core_loans.domain.model.Loan
import com.example.nesterovhomework.core_loans.domain.model.LoanState
import com.example.nesterovhomework.core_loans.data.remote.dto.LoanDto
import javax.inject.Inject

class LoanDtoMapper @Inject constructor() {

    fun fromDto(loanDto: LoanDto): Loan =
        Loan(
            id = loanDto.id,
            firstName = loanDto.firstName,
            lastName = loanDto.lastName,
            phoneNumber = loanDto.phoneNumber,
            amount = loanDto.amount,
            percent = loanDto.percent,
            period = loanDto.period,
            date = loanDto.date,
            state = LoanState.valueOf(loanDto.state)
        )

    fun toDto(loan: Loan): LoanDto =
        LoanDto(
            id = loan.id,
            firstName = loan.firstName,
            lastName = loan.lastName,
            phoneNumber = loan.phoneNumber,
            amount = loan.amount,
            percent = loan.percent,
            period = loan.period,
            date = loan.date,
            state = loan.state.name
        )

    fun toModelList(loanListDto: List<LoanDto>): List<Loan> =
        loanListDto.map { fromDto(it) }

    fun toDtoList(loanList: List<Loan>): List<LoanDto> =
        loanList.map { toDto(it) }
}