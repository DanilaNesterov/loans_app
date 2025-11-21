package com.example.nesterovhomework.core_loans.mapper

import com.example.nesterovhomework.core_loans.entity.LoanConditions
import com.example.nesterovhomework.core_ui.model.LoanConditionsUiModel
import javax.inject.Inject

class LoanConditionsUiMapper @Inject constructor() {

    fun toUi(loanConditions: LoanConditions): LoanConditionsUiModel =
        LoanConditionsUiModel(
            maxAmount = loanConditions.maxAmount.toFloat(),
            percent = "${loanConditions.percent} %",
            period = loanConditions.period.toString()
        )
}