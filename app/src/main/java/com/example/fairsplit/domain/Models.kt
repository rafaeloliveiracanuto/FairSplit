package com.example.fairsplit.domain

data class Participant(
    val id: Long,
    val name: String,
)

data class Expense(
    val amountInCents: Long,
    val payerId: Long? = null,
) {
    val isShared: Boolean get() = payerId == null
}

data class ParticipantShare(
    val participant: Participant,
    val amountInCents: Long,
)
