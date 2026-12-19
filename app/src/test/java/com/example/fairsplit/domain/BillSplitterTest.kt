package com.example.fairsplit.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class BillSplitterTest {

    private val ana = Participant(id = 1, name = "Ana")
    private val bruno = Participant(id = 2, name = "Bruno")
    private val jose = Participant(id = 3, name = "José Pereira")
    private val everyone = listOf(ana, bruno, jose)

    @Test
    fun `shared expenses are divided equally`() {
        val expenses = listOf(Expense(4_500), Expense(1_500))

        val shares = BillSplitter.split(everyone, expenses)

        assertEquals(listOf(2_000L, 2_000L, 2_000L), shares.map { it.amountInCents })
    }

    @Test
    fun `individual expense is paid only by its payer`() {
        val expenses = listOf(Expense(4_500), Expense(1_500), Expense(1_000, payerId = jose.id))

        val shares = BillSplitter.split(everyone, expenses)

        assertEquals(
            listOf(ParticipantShare(ana, 2_000), ParticipantShare(bruno, 2_000), ParticipantShare(jose, 3_000)),
            shares,
        )
    }

    @Test
    fun `leftover cents are distributed so shares add up to the total`() {
        val shares = BillSplitter.split(everyone, listOf(Expense(1_000)))

        assertEquals(listOf(334L, 333L, 333L), shares.map { it.amountInCents })
    }

    @Test
    fun `no participants results in no shares`() {
        assertEquals(emptyList<ParticipantShare>(), BillSplitter.split(emptyList(), listOf(Expense(1_000))))
    }
}
