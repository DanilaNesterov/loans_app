package com.example.nesterovhomework.core_ui.model

data class LoanUiModel(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val amount: String,
    val percent: String,
    val period: String,
    val shortDate: String,
    val fullDate: String,
    val state: String,
)