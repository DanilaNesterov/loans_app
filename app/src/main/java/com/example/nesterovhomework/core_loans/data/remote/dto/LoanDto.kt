package com.example.nesterovhomework.core_loans.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoanDto(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val amount: Double,
    val percent: Double,
    val period: Int,
    val date: String,
    val state: String
)
