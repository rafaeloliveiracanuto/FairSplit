package com.example.fairsplit.domain

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

object Money {

    private const val CENT_DIGITS = 2
    private val brazilLocale = Locale.forLanguageTag("pt-BR")

    fun parseToCents(input: String): Long? {
        val amount = input.trim().replace(',', '.').toBigDecimalOrNull()?.stripTrailingZeros()
            ?: return null
        val isValid = amount.signum() > 0 && amount.scale() <= CENT_DIGITS
        return if (isValid) amount.movePointRight(CENT_DIGITS).longValueExact() else null
    }

    fun format(amountInCents: Long): String =
        NumberFormat.getCurrencyInstance(brazilLocale).format(BigDecimal.valueOf(amountInCents, CENT_DIGITS))
}
