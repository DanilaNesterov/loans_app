package com.example.nesterovhomework.core_loans.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [LoanEntity::class],
    version = LoanDatabase.Companion.DATABASE_VERSION,
    exportSchema = false
)
abstract class LoanDatabase: RoomDatabase() {

    abstract fun loansDao(): LoanDao

    companion object {
        const val LOAN_DATABASE_NAME = "LOAN_DATABASE"
        const val DATABASE_VERSION = 1
    }
}