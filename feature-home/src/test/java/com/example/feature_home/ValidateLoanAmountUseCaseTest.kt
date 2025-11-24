package com.example.feature_home

import com.example.feature_home.usecase.ValidateLoanAmountUseCase
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidateLoanAmountUseCaseTest {

    private val useCase = ValidateLoanAmountUseCase()
    private val maxAmount = 100_000L

    @Test
    fun `amount less than min EXPECT error`() {
        val result = useCase(500, maxAmount)
        assertFalse(result.successful)
    }

    @Test
    fun `amount more than max EXPECT error`() {
        val result = useCase(200_000, maxAmount)
        assertFalse(result.successful)
    }

    @Test
    fun `amount in valid range EXPECT success`() {
        val result = useCase(50_000, maxAmount)
        assertTrue(result.successful)
    }

    @Test
    fun `amount equal min EXPECT success`() {
        val result = useCase(1000, maxAmount)
        assertTrue(result.successful)
    }

    @Test
    fun `amount equal max EXPECT success`() {
        val result = useCase(maxAmount, maxAmount)
        assertTrue(result.successful)
    }
}