package com.example.core_ui.model

data class ValidationResult(
    val successful: Boolean,
    val errorMessage: UiText? = null
)