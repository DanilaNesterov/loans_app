package com.example.nesterovhomework.core_loans.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface LoanApiService {

    @POST("loans")
    suspend fun createLoanRequest(
        @Body loanRequest: LoanRequestDto
    ): LoanDto

    @GET("loans/{id}")
    suspend fun getLoanById(
        @Path("id") id: Long
    ): LoanDto

    @GET("loans/all")
    suspend fun getLoanHistory(): List<LoanDto>

    @GET("loans/conditions")
    suspend fun getLoanConditions(): LoanConditionsDto
}