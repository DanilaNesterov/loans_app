package com.example.nesterovhomework.core_network.error

import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

class NetworkExceptionConverter @Inject constructor() {

    fun convert(throwable: Throwable): Throwable = when (throwable) {
        is UnknownHostException,
        is ConnectException       -> NoInternetException(throwable.message)
        is SocketTimeoutException -> TimeoutException(throwable.message)
        else                      -> InnerException(throwable.message)
    }
}