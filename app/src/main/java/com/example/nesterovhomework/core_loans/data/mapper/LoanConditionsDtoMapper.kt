package com.example.nesterovhomework.core_loans.data.mapper

import com.example.nesterovhomework.core_loans.domain.model.LoanConditions
import com.example.nesterovhomework.core_loans.data.remote.dto.LoanConditionsDto
import javax.inject.Inject

class LoanConditionsDtoMapper @Inject constructor() {

    fun fromDto(loanConditionsDto: LoanConditionsDto) =
        LoanConditions(
            maxAmount = loanConditionsDto.maxAmount,
            percent = loanConditionsDto.percent,
            period = loanConditionsDto.period
        )
}