package com.example.feature_loan_application

import com.example.feature_loan_application.usecase.ValidateLastNameUseCase
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidateLastNameUseCaseTest {

    private val useCase = ValidateLastNameUseCase()

    @Test
    fun `last name is blank EXPECT error`() {
        val result = useCase("")
        assertFalse(result.successful)
    }

    @Test
    fun `last name with invalid characters EXPECT error`() {
        val result = useCase("Ivanov")
        assertFalse(result.successful)
    }

    @Test
    fun `last name valid EXPECT success`() {
        val result = useCase("Иванов")
        assertTrue(result.successful)
    }
}