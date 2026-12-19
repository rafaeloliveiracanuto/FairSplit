package com.example.fairsplit.data.repository

import com.example.fairsplit.data.local.ExpenseDao
import com.example.fairsplit.data.local.ExpenseEntity
import com.example.fairsplit.data.local.toDomain
import com.example.fairsplit.data.local.toEntity
import com.example.fairsplit.domain.Expense
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ExpenseRepository(private val dao: ExpenseDao) {

    val expenses: Flow<List<Expense>> =
        dao.observeAll().map { entities -> entities.map(ExpenseEntity::toDomain) }

    suspend fun add(expense: Expense) = dao.insert(expense.toEntity())
}
