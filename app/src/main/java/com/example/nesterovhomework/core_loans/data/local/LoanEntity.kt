package com.example.nesterovhomework.core_loans.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.nesterovhomework.core_loans.data.local.LoanEntity.Companion.TABLE_LOANS

@Entity(tableName = TABLE_LOANS)
data class LoanEntity(
    @PrimaryKey
    val id: Long,

    @ColumnInfo(name = FIELD_FIRST_NAME)
    val firstName: String,

    @ColumnInfo(name = FIELD_LAST_NAME)
    val lastName: String,

    @ColumnInfo(name = FIELD_PHONE_NUMBER)
    val phoneNumber: String,

    @ColumnInfo(name = FIELD_AMOUNT)
    val amount: Double,

    @ColumnInfo(name = FIELD_PERCENT)
    val percent: Double,

    @ColumnInfo(name = FIELD_PERIOD)
    val period: Int,

    @ColumnInfo(name = FIELD_DATE)
    val date: String,

    @ColumnInfo(name = FIELD_STATE)
    val state: String
) {
    companion object {
        const val TABLE_LOANS = "loans"

        const val FIELD_FIRST_NAME = "first_name"

        const val FIELD_LAST_NAME = "last_name"

        const val FIELD_PHONE_NUMBER = "phone_number"

        const val FIELD_AMOUNT = "amount"

        const val FIELD_PERCENT = "percent"

        const val FIELD_PERIOD = "period"

        const val FIELD_DATE = "date"

        const val FIELD_STATE = "state"
    }
}

