package com.example.fairsplit.data.local

import com.example.fairsplit.domain.Expense
import com.example.fairsplit.domain.Participant

fun ParticipantEntity.toDomain() = Participant(id = id, name = name)

fun ExpenseEntity.toDomain() = Expense(
    amountInCents = amountInCents,
    payerId = payerId.takeUnless { isShared },
)

fun Expense.toEntity() = ExpenseEntity(
    amountInCents = amountInCents,
    isShared = isShared,
    payerId = payerId,
)
