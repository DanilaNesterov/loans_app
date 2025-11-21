package com.example.nesterovhomework.core_network.error

import java.io.IOException

data class NoInternetException(override val message: String?) : IOException(message)

data class TimeoutException(override val message: String?) : IOException(message)

data class NotFoundException(override val message: String) : IOException(message)

data class InternalServerErrorException(override val message: String) : IOException(message)

data class BadRequestException(override val message: String?) : IOException(message)

data class InnerException(override val message: String?) : IOException(message)