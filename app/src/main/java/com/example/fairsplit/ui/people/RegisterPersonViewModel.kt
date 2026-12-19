package com.example.fairsplit.ui.people

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.viewModelScope
import com.example.fairsplit.R
import com.example.fairsplit.data.repository.PersonRepository
import com.example.fairsplit.ui.common.MessagingViewModel
import com.example.fairsplit.ui.common.PersonRow
import com.example.fairsplit.ui.common.stateWhileSubscribed
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class RegisterPersonViewModel(private val repository: PersonRepository) : MessagingViewModel() {

    var name by mutableStateOf("")
        private set

    val suggestions: StateFlow<List<String>> = snapshotFlow { name.trim() }
        .flatMapLatest { query ->
            if (query.isEmpty()) flowOf(emptyList()) else repository.suggestNames(query)
        }
        .stateWhileSubscribed(viewModelScope, emptyList())

    val participants: StateFlow<List<PersonRow>> = repository.participants
        .map { participants -> participants.map { PersonRow(it.id, it.name) } }
        .stateWhileSubscribed(viewModelScope, emptyList())

    fun onNameChange(value: String) {
        name = value
    }

    fun register() {
        val trimmedName = name.trim()
        if (trimmedName.isEmpty()) {
            showMessage(R.string.error_empty_name)
            return
        }
        viewModelScope.launch {
            val isNewParticipant = repository.register(trimmedName)
            name = ""
            showMessage(if (isNewParticipant) R.string.person_registered else R.string.person_already_registered)
        }
    }
}
