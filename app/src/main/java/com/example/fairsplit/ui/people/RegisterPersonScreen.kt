package com.example.fairsplit.ui.people

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fairsplit.R
import com.example.fairsplit.ui.common.AppViewModelProvider
import com.example.fairsplit.ui.common.DropdownField
import com.example.fairsplit.ui.common.FairSplitScaffold
import com.example.fairsplit.ui.common.PersonList

@Composable
fun RegisterPersonScreen(
    onBack: () -> Unit,
    viewModel: RegisterPersonViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val suggestions by viewModel.suggestions.collectAsStateWithLifecycle()
    val participants by viewModel.participants.collectAsStateWithLifecycle()

    FairSplitScaffold(
        title = stringResource(R.string.menu_register_people),
        onBack = onBack,
        messages = viewModel.messages,
    ) {
        DropdownField(
            value = viewModel.name,
            onValueChange = viewModel::onNameChange,
            label = stringResource(R.string.person_name_label),
            options = suggestions,
            optionLabel = { it },
            onOptionSelected = viewModel::onNameChange,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
        )
        Button(onClick = viewModel::register, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.register_button))
        }
        Text(stringResource(R.string.participants_title), style = MaterialTheme.typography.titleMedium)
        PersonList(
            rows = participants,
            emptyMessage = stringResource(R.string.no_participants),
            modifier = Modifier.weight(1f),
        )
    }
}
