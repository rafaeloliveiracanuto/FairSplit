package com.example.fairsplit.ui.split

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fairsplit.data.repository.ExpenseRepository
import com.example.fairsplit.data.repository.PersonRepository
import com.example.fairsplit.domain.BillSplitter
import com.example.fairsplit.domain.Money
import com.example.fairsplit.ui.common.PersonRow
import com.example.fairsplit.ui.common.stateWhileSubscribed
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine

data class SplitBillUiState(
    val shares: List<PersonRow> = emptyList(),
    val total: String = Money.format(0),
)

class SplitBillViewModel(
    personRepository: PersonRepository,
    expenseRepository: ExpenseRepository,
) : ViewModel() {

    val uiState: StateFlow<SplitBillUiState> = combine(
        personRepository.participants,
        expenseRepository.expenses,
    ) { participants, expenses ->
        SplitBillUiState(
            shares = BillSplitter.split(participants, expenses).map { share ->
                PersonRow(share.participant.id, share.participant.name, Money.format(share.amountInCents))
            },
            total = Money.format(expenses.sumOf { it.amountInCents }),
        )
    }.stateWhileSubscribed(viewModelScope, SplitBillUiState())
}
