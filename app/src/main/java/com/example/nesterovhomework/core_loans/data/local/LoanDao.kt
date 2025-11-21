package com.example.nesterovhomework.core_loans.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface LoanDao {

    @Query("SELECT * FROM ${LoanEntity.TABLE_LOANS}")
    suspend fun getLoans(): List<LoanEntity>

    @Query("SELECT * FROM ${LoanEntity.TABLE_LOANS} WHERE id = :id")
    suspend fun getLoanById(id : Long): LoanEntity

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLoans(loans: List<LoanEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLoan(loan: LoanEntity)

    @Query("DELETE FROM ${LoanEntity.TABLE_LOANS}")
    suspend fun deleteAllLoans()
}