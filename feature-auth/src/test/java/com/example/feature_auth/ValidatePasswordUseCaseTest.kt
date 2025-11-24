package com.example.feature_auth

import com.example.feature_auth.usecase.ValidatePasswordUseCase
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatePasswordUseCaseTest {

    private val useCase = ValidatePasswordUseCase()

    @Test
    fun `password is blank EXPECT error`() {
        val result = useCase("")
        assertFalse(result.successful)
    }

    @Test
    fun `password too short EXPECT error`() {
        val result = useCase("uda31")
        assertFalse(result.successful)
    }

    @Test
    fun `password with invalid characters EXPECT error`() {
        val result = useCase("аыфыф213214@в")
        assertFalse(result.successful)
    }

    @Test
    fun `password with only digits EXPECT error`() {
        val result = useCase("421421521244212")
        assertFalse(result.successful)
    }

    @Test
    fun `password with only letters EXPECT error`() {
        val result = useCase("dsafsafsafsaffas")
        assertFalse(result.successful)
    }

    @Test
    fun `password valid EXPECT success`() {
        val result = useCase("myPassword123")
        assertTrue(result.successful)
    }
}