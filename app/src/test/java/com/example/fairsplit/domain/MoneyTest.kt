package com.example.fairsplit.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MoneyTest {

    @Test
    fun `parses whole and decimal amounts with comma or dot`() {
        assertEquals(1_000L, Money.parseToCents("10"))
        assertEquals(1_050L, Money.parseToCents("10,5"))
        assertEquals(1_050L, Money.parseToCents(" 10.50 "))
        assertEquals(1_000L, Money.parseToCents("10,000"))
    }

    @Test
    fun `rejects invalid amounts`() {
        listOf("", "abc", "0", "-5", "10,555").forEach { input ->
            assertNull(input, Money.parseToCents(input))
        }
    }
}
