package com.example.fairsplit.ui.common

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.fairsplit.AppContainer
import com.example.fairsplit.FairSplitApplication
import com.example.fairsplit.ui.expenses.AddExpenseViewModel
import com.example.fairsplit.ui.people.RegisterPersonViewModel
import com.example.fairsplit.ui.split.SplitBillViewModel

object AppViewModelProvider {

    val Factory = viewModelFactory {
        initializer { RegisterPersonViewModel(container().personRepository) }
        initializer {
            AddExpenseViewModel(container().personRepository, container().expenseRepository)
        }
        initializer {
            SplitBillViewModel(container().personRepository, container().expenseRepository)
        }
    }

    private fun CreationExtras.container(): AppContainer =
        (this[APPLICATION_KEY] as FairSplitApplication).container
}
