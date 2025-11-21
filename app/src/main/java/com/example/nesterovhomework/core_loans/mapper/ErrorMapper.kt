package com.example.nesterovhomework.core_loans.mapper

import com.example.nesterovhomework.core_network.error.BadRequestException
import com.example.nesterovhomework.core_network.error.InternalServerErrorException
import com.example.nesterovhomework.core_network.error.NoInternetException
import com.example.nesterovhomework.core_network.error.NotFoundException
import com.example.nesterovhomework.core_network.error.TimeoutException
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import javax.inject.Inject

class ErrorMapper @Inject constructor() {

    fun throwableToErrorMessage(t: Throwable): ErrorMessage = when (t) {
        is NoInternetException          -> ErrorMessage.NoInternet
        is TimeoutException             -> ErrorMessage.Timeout
        is NotFoundException            -> ErrorMessage.NotFound
        is InternalServerErrorException -> ErrorMessage.Server
        is BadRequestException          -> ErrorMessage.BadRequest
        else                            -> ErrorMessage.Unknown(t.message)
    }
}