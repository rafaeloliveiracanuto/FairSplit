package com.example.fairsplit.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {

    @Insert
    suspend fun insert(expense: ExpenseEntity)

    @Query("SELECT * FROM $EXPENSES_TABLE")
    fun observeAll(): Flow<List<ExpenseEntity>>
}
