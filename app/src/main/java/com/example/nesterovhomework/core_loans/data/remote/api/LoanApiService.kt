package com.example.nesterovhomework.core_loans.data.remote.api

import com.example.nesterovhomework.core_loans.data.remote.dto.LoanConditionsDto
import com.example.nesterovhomework.core_loans.data.remote.dto.LoanDto
import com.example.nesterovhomework.core_loans.data.remote.dto.LoanRequestDto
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