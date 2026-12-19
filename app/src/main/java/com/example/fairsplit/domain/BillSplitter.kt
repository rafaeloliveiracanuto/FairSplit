package com.example.fairsplit.domain

object BillSplitter {

    fun split(participants: List<Participant>, expenses: List<Expense>): List<ParticipantShare> {
        if (participants.isEmpty()) return emptyList()

        val sharedTotal = expenses.filter { it.isShared }.sumOf { it.amountInCents }
        val baseShare = sharedTotal / participants.size
        val leftoverCents = sharedTotal % participants.size
        val individualTotals = expenses
            .filterNot { it.isShared }
            .groupBy { it.payerId }
            .mapValues { (_, payerExpenses) -> payerExpenses.sumOf { it.amountInCents } }

        return participants.mapIndexed { index, participant ->
            val sharedPart = baseShare + if (index < leftoverCents) 1 else 0
            val individualPart = individualTotals[participant.id] ?: 0L
            ParticipantShare(participant, sharedPart + individualPart)
        }
    }
}
