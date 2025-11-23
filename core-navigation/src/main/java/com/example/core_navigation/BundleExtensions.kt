package com.example.core_navigation

import android.os.Build
import android.os.Bundle
import com.example.core_loans.domain.model.LoanRequest

private const val LOAN_REQUEST = "loanRequest"
private const val LOAN_ID = "loanId"
private const val SHOW_APP_BAR = "ShowAppBar"

fun Bundle.putLoanRequest(loanRequest: LoanRequest) =
    putParcelable(LOAN_REQUEST, loanRequest)

fun Bundle?.getLoanRequest(): LoanRequest? =
    this?.let {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            getParcelable(LOAN_REQUEST, LoanRequest::class.java)
        } else {
            getParcelable(LOAN_REQUEST) as? LoanRequest
        }
    }

fun Bundle.putLoanId(loanId: Long) =
    putLong(LOAN_ID, loanId)

fun Bundle?.getLoanId(): Long? =
    this?.getLong(LOAN_ID)


fun Bundle?.getShowAppBar(): Boolean? =
    this?.getBoolean(SHOW_APP_BAR, false) ?: false