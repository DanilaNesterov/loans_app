package com.example.nesterovhomework.core_network.error

import okhttp3.Response
import java.net.HttpURLConnection.HTTP_BAD_REQUEST
import java.net.HttpURLConnection.HTTP_INTERNAL_ERROR
import java.net.HttpURLConnection.HTTP_NOT_FOUND
import javax.inject.Inject

class HttpErrorConverter @Inject constructor() {

    fun createException(response: Response): Throwable {
        return when (response.code) {
            HTTP_NOT_FOUND      -> NotFoundException(response.message)
            HTTP_INTERNAL_ERROR -> InternalServerErrorException(response.message)
            HTTP_BAD_REQUEST    -> BadRequestException(response.message)
            else                -> InnerException(response.message)
        }
    }
}