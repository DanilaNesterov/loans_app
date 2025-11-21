package com.example.nesterovhomework.core_ui.model

sealed interface ErrorMessage {

    data object NoInternet : ErrorMessage

    data object Timeout : ErrorMessage

    data object NotFound : ErrorMessage

    data object Server : ErrorMessage

    data object BadRequest : ErrorMessage

    data class Unknown(val message: String?) : ErrorMessage

}