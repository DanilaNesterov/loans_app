package com.example.feature_auth.presentation

data class ValidationResult(
    val successful: Boolean,
    val errorMessage: String? = null
)