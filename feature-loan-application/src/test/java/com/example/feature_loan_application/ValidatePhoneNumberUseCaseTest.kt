package com.example.feature_loan_application

import com.example.feature_loan_application.usecase.ValidatePhoneNumberUseCase
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatePhoneNumberUseCaseTest {

    private val useCase = ValidatePhoneNumberUseCase()

    @Test
    fun `phone number is blank EXPECT error`() {
        val result = useCase("")
        assertFalse(result.successful)
    }

    @Test
    fun `phone number invalid EXPECT error`() {
        val result = useCase("79123214")
        assertFalse(result.successful)
    }

    @Test
    fun `phone number valid EXPECT success`() {
        val result = useCase("79834235674")
        assertTrue(result.successful)
    }
}