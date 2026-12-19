package com.example.fairsplit.ui.expenses

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.fairsplit.R
import com.example.fairsplit.data.repository.ExpenseRepository
import com.example.fairsplit.data.repository.PersonRepository
import com.example.fairsplit.domain.Expense
import com.example.fairsplit.domain.Money
import com.example.fairsplit.domain.Participant
import com.example.fairsplit.ui.common.MessagingViewModel
import com.example.fairsplit.ui.common.stateWhileSubscribed
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AddExpenseViewModel(
    personRepository: PersonRepository,
    private val expenseRepository: ExpenseRepository,
) : MessagingViewModel() {

    var amount by mutableStateOf("")
        private set

    var isShared by mutableStateOf(false)
        private set

    var payer by mutableStateOf<Participant?>(null)
        private set

    val participants: StateFlow<List<Participant>> = personRepository.participants
        .stateWhileSubscribed(viewModelScope, emptyList())

    val isPayerSelectionEnabled: Boolean get() = !isShared

    fun onAmountChange(value: String) {
        amount = value
    }

    fun onSharedChange(value: Boolean) {
        isShared = value
    }

    fun onPayerSelected(participant: Participant) {
        payer = participant
    }

    fun addExpense() {
        val amountInCents = Money.parseToCents(amount)
        if (amountInCents == null) {
            showMessage(R.string.error_invalid_amount)
            return
        }
        val selectedPayer = payer
        if (!isShared && selectedPayer == null) {
            showMessage(R.string.error_select_payer)
            return
        }
        val expense = Expense(amountInCents, payerId = if (isShared) null else selectedPayer?.id)
        viewModelScope.launch {
            expenseRepository.add(expense)
            amount = ""
            showMessage(R.string.expense_added)
        }
    }
}
