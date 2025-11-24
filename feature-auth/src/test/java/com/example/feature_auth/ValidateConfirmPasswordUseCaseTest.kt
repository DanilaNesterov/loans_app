package com.example.feature_auth

import com.example.feature_auth.usecase.ValidateConfirmPasswordUseCase
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidateConfirmPasswordUseCaseTest {

    private val useCase = ValidateConfirmPasswordUseCase()

    @Test
    fun `confirm password don't math EXPECT error`() {
        val result = useCase("password123", "password321")
        assertFalse(result.successful)
    }

    @Test
    fun `confirm password math EXPECT success`() {
        val result = useCase("password123", "password123")
        assertTrue(result.successful)
    }
}