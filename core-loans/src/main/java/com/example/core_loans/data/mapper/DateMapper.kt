package com.example.core_loans.data.mapper

import java.time.LocalDate
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.inject.Inject

class DateMapper @Inject constructor(
    private val zoneId: ZoneId = ZoneId.systemDefault(),
    private val locale: Locale = Locale.getDefault()
) {

    private val fullFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    private val shortFormatter = DateTimeFormatter.ofPattern("d MMMM, EEE", locale)

    fun toFull(date: String): String {
        return parse(date).format(fullFormatter)
    }

    fun toShort(date: String): String {
        return parse(date).format(shortFormatter)
    }

    private fun parse(date: String): LocalDate =
        OffsetDateTime.parse(date)
            .atZoneSameInstant(zoneId)
            .toLocalDate()
}