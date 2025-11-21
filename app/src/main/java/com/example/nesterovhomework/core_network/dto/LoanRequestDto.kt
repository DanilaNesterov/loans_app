package com.example.nesterovhomework.core_network.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoanRequestDto(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val amount: Long?,
    val percent: Double?,
    val period: Int?
)
