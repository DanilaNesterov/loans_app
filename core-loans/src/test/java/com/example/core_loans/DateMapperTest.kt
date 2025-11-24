package com.example.core_loans

import com.example.core_loans.data.mapper.DateMapper
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.ZoneId
import java.util.Locale

class DateMapperTest {

    private val testDate = "2025-11-24T09:55:10.513Z"

    private val zone = ZoneId.of("Asia/Tomsk")
    private val locale = Locale.forLanguageTag("ru-RU")

    private val mapper = DateMapper(zone, locale)

    @Test
    fun `to full date EXPECT formatted date`() {
        val result = mapper.toFull(testDate)
        assertEquals("24.11.2025", result)
    }

    @Test
    fun `to short date EXPECT formatted date`() {
        val result = mapper.toShort(testDate)
        assertEquals("24 ноября, пн", result)
    }
}