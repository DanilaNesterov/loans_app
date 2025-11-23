package com.example.core_loans.domain.model

data class LoanConditions(
    val maxAmount: Long,
    val percent: Double,
    val period: Int
)