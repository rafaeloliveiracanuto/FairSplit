package com.example.fairsplit.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [KnownPersonEntity::class, ParticipantEntity::class, ExpenseEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class FairSplitDatabase : RoomDatabase() {

    abstract fun personDao(): PersonDao

    abstract fun expenseDao(): ExpenseDao

    companion object {
        private const val DATABASE_NAME = "fair_split.db"

        fun create(context: Context): FairSplitDatabase =
            Room.databaseBuilder(context, FairSplitDatabase::class.java, DATABASE_NAME).build()
    }
}
