package com.example.core_loans.data.mapper

import com.example.core_loans.data.remote.LoanConditionsDto
import com.example.core_loans.domain.model.LoanConditions
import javax.inject.Inject

class LoanConditionsDtoMapper @Inject constructor() {

    fun fromDto(loanConditionsDto: LoanConditionsDto) =
        LoanConditions(
            maxAmount = loanConditionsDto.maxAmount,
            percent = loanConditionsDto.percent,
            period = loanConditionsDto.period
        )
}