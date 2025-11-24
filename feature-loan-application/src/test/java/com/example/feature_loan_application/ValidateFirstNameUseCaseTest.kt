package com.example.feature_loan_application

import com.example.feature_loan_application.usecase.ValidateFirstNameUseCase
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidateFirstNameUseCaseTest {

    private val useCase = ValidateFirstNameUseCase()

    @Test
    fun `first name is blank EXPECT error`() {
        val result = useCase("")
        assertFalse(result.successful)
    }

    @Test
    fun `first name with invalid characters EXPECT error`() {
        val result = useCase("Ivan")
        assertFalse(result.successful)
    }

    @Test
    fun `first name valid EXPECT success`() {
        val result = useCase("Иван")
        assertTrue(result.successful)
    }
}