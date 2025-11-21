package com.example.nesterovhomework.core_loans.data.local

import androidx.room.Dao
import androidx.room.Query

@Dao
interface LoanDao {

    @Query("SELECT * FROM ${LoanEntity.TABLE_LOANS}")
    suspend fun getLoans(): List<LoanEntity>

    @Query("SELECT * FROM ${LoanEntity.TABLE_LOANS} WHERE id = :id")
    suspend fun getLoanById(id : Long): LoanEntity

    @Query("DELETE FROM ${LoanEntity.TABLE_LOANS}")
    suspend fun clearLoans()
}