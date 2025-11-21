package com.example.nesterovhomework.core_loans.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoanConditionsDto(
    val maxAmount: Long,
    val percent: Double,
    val period: Int
)