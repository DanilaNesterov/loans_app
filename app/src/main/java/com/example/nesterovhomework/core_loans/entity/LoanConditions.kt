package com.example.nesterovhomework.core_loans.entity

data class LoanConditions(
    val maxAmount: Long,
    val percent: Double,
    val period: Int
)