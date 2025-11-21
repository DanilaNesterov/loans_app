package com.example.nesterovhomework.core_auth.entity

import com.example.nesterovhomework.core_loans.entity.LoanState

data class Loan(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val amount: Double,
    val percent: Double,
    val period: Int,
    val date: String,
    val state: LoanState
)