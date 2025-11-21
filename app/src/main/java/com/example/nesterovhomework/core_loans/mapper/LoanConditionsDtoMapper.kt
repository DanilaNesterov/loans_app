package com.example.nesterovhomework.core_loans.mapper

import com.example.nesterovhomework.core_loans.entity.LoanConditions
import com.example.nesterovhomework.core_network.dto.LoanConditionsDto
import javax.inject.Inject

class LoanConditionsDtoMapper @Inject constructor() {

    fun toModel(loanConditionsDto: LoanConditionsDto) =
        LoanConditions(
            maxAmount = loanConditionsDto.maxAmount,
            percent = loanConditionsDto.percent,
            period = loanConditionsDto.period
        )

    fun toDto(loanConditions: LoanConditions) =
        LoanConditionsDto(
            maxAmount = loanConditions.maxAmount,
            percent = loanConditions.percent,
            period = loanConditions.period
        )
}