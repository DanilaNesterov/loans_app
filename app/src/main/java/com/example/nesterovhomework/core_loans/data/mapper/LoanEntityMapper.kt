package com.example.nesterovhomework.core_loans.data.mapper

import com.example.nesterovhomework.core_loans.data.local.LoanEntity
import com.example.nesterovhomework.core_loans.domain.model.Loan
import com.example.nesterovhomework.core_loans.domain.model.LoanState
import javax.inject.Inject

class LoanEntityMapper @Inject constructor() {

    fun toEntity(loan: Loan) =
        LoanEntity(
            id = loan.id,
            firstName = loan.firstName,
            lastName = loan.lastName,
            phoneNumber = loan.phoneNumber,
            amount = loan.amount,
            percent = loan.percent,
            period = loan.period,
            date = loan.date,
            state = loan.state.name
        )

    fun fromEntity(loan: LoanEntity) =
        Loan(
            id = loan.id,
            firstName = loan.firstName,
            lastName = loan.lastName,
            phoneNumber = loan.phoneNumber,
            amount = loan.amount,
            percent = loan.percent,
            period = loan.period,
            date = loan.date,
            state = LoanState.valueOf(loan.state)
        )

    fun toEntities(list: List<Loan>): List<LoanEntity> =
        list.map { toEntity(it) }

    fun fromEntities(list: List<LoanEntity>): List<Loan> =
        list.map { fromEntity(it) }
}