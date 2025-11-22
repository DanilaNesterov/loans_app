package com.example.nesterovhomework.core_navigation

import android.os.Build
import android.os.Bundle
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest

private const val LOAN_REQUEST = "loanRequest"
private const val LOAN_ID = "loanId"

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
    this?.let {
        getLong(LOAN_ID).takeIf {
            containsKey(LOAN_ID)
        }
    }