package com.example.feature_auth

import com.example.feature_auth.usecase.ValidateUsernameUseCase
import org.junit.Test
import org.junit.Assert.*

class ValidateUsernameUseCaseTest {

    private val useCase  = ValidateUsernameUseCase()

    @Test
    fun `username is blank EXPECT error`() {
        val result = useCase("")
        assertFalse(result.successful)
    }

    @Test
    fun `username too short EXPECT error`() {
        val result = useCase("us1")
        assertFalse(result.successful)
    }

    @Test
    fun `username too long EXPECT error`() {
        val result = useCase("use313r241412412321455124211")
        assertFalse(result.successful)
    }

    @Test
    fun `username with only digits EXPECT error`() {
        val result = useCase("32131234")
        assertFalse(result.successful)
    }

    @Test
    fun `username with invalid characters EXPECT error`() {
        val result = useCase("юзер1")
        assertFalse(result.successful)
    }

    @Test
    fun `username start with digit EXPECT error`() {
        val result = useCase("1username")
        assertFalse(result.successful)
    }

    @Test
    fun `username valid EXPECT success`() {
        val result = useCase("username123")
        assertTrue(result.successful)
    }
}