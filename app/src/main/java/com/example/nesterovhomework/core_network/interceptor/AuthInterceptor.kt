package com.example.nesterovhomework.core_network.interceptor

import com.example.nesterovhomework.core_auth.datasource.TokenDataSource
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenDataSource: TokenDataSource
) : Interceptor {

    companion object {
        private const val HEADER_AUTHORIZATION = "Authorization"
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = tokenDataSource.getToken()
        val request = chain.request()
        return if (!token.isNullOrBlank()) {
            val newRequest = request
                .newBuilder()
                .header(HEADER_AUTHORIZATION, token)
                .build()

            chain.proceed(newRequest)

        } else {
            chain.proceed(request)
        }
    }
}