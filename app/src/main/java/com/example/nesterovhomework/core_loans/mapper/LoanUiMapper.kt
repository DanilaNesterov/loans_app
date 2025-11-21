package com.example.nesterovhomework.core_loans.mapper

import android.content.Context
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_auth.entity.Loan
import com.example.nesterovhomework.core_loans.entity.LoanState
import com.example.nesterovhomework.core_ui.model.LoanStateColor
import com.example.nesterovhomework.core_ui.model.LoanUiModel
import javax.inject.Inject

class LoanUiMapper @Inject constructor(
    private val dateMapper: DateMapper,
    private val context: Context
) {

    fun toUi(loan: Loan): LoanUiModel =
        LoanUiModel(
            id = loan.id,
            firstName = loan.firstName,
            lastName = loan.lastName,
            phoneNumber = loan.phoneNumber,
            amount = loan.amount.toInt().toString(),
            percent = loan.percent.toString(),
            period = loan.period.toString(),
            shortDate = dateMapper.toShort(loan.date),
            fullDate = dateMapper.toFull(loan.date),
            state = loanStateToString(loan.state),
        )

    private fun loanStateToString(state: LoanState): String = when (state) {
        LoanState.REGISTERED -> context.getString(R.string.loan_status_registered)
        LoanState.REJECTED -> context.getString(R.string.loan_status_rejected)
        LoanState.APPROVED -> context.getString(R.string.loan_status_approved)
    }
}