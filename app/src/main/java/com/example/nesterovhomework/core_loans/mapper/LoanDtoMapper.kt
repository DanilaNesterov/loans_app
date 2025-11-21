package com.example.nesterovhomework.core_loans.mapper

import com.example.nesterovhomework.core_auth.entity.Loan
import com.example.nesterovhomework.core_loans.entity.LoanState
import com.example.nesterovhomework.core_network.dto.LoanDto
import javax.inject.Inject

class LoanDtoMapper @Inject constructor() {

    fun toModel(loanDto: LoanDto): Loan =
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
        loanListDto.map { toModel(it) }

    fun toDtoList(loanList: List<Loan>): List<LoanDto> =
        loanList.map { toDto(it) }
}