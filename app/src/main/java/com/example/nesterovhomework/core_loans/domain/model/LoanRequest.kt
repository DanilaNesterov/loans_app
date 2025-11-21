package com.example.nesterovhomework.core_loans.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class LoanRequest(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val amount: Long?,
    val percent: Double?,
    val period: Int?
) : Parcelable


