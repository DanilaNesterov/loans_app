package com.example.nesterovhomework.core_network.interceptor

import android.util.Log
import com.example.nesterovhomework.core_network.error.HttpErrorConverter
import com.example.nesterovhomework.core_network.error.NetworkExceptionConverter
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class ErrorInterceptor @Inject constructor(
    private val networkExceptionConverter: NetworkExceptionConverter,
    private val httpErrorConverter: HttpErrorConverter
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val response = runCatching { chain.proceed(chain.request()) }
            .recoverCatching { throwable ->
                throw networkExceptionConverter.convert(throwable)
            }
            .getOrThrow()

        if (!response.isSuccessful) {
            val bodyString = response.body?.string() ?: "empty body"
            Log.e("ErrorInterceptor", "HTTP ${response.code} ${response.message} body: $bodyString")
            throw httpErrorConverter.createException(response)
        }

        return response
    }
}