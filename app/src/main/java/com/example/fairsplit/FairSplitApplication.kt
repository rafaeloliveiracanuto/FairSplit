package com.example.fairsplit

import android.app.Application
import android.content.Context
import com.example.fairsplit.data.local.FairSplitDatabase
import com.example.fairsplit.data.repository.ExpenseRepository
import com.example.fairsplit.data.repository.PersonRepository

class FairSplitApplication : Application() {
    val container by lazy { AppContainer(this) }
}

class AppContainer(context: Context) {
    private val database = FairSplitDatabase.create(context)

    val personRepository = PersonRepository(database.personDao())
    val expenseRepository = ExpenseRepository(database.expenseDao())
}
