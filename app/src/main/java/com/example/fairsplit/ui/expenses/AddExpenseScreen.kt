package com.example.fairsplit.ui.expenses

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fairsplit.R
import com.example.fairsplit.ui.common.AppViewModelProvider
import com.example.fairsplit.ui.common.DropdownField
import com.example.fairsplit.ui.common.FairSplitScaffold

@Composable
fun AddExpenseScreen(
    onBack: () -> Unit,
    viewModel: AddExpenseViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val participants by viewModel.participants.collectAsStateWithLifecycle()

    FairSplitScaffold(
        title = stringResource(R.string.menu_add_expenses),
        onBack = onBack,
        messages = viewModel.messages,
    ) {
        OutlinedTextField(
            value = viewModel.amount,
            onValueChange = viewModel::onAmountChange,
            label = { Text(stringResource(R.string.expense_amount_label)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth(),
        )
        LabeledCheckbox(
            label = stringResource(R.string.shared_expense_label),
            checked = viewModel.isShared,
            onCheckedChange = viewModel::onSharedChange,
        )
        DropdownField(
            value = viewModel.payer?.name.orEmpty(),
            label = stringResource(R.string.payer_label),
            options = participants,
            optionLabel = { it.name },
            onOptionSelected = viewModel::onPayerSelected,
            enabled = viewModel.isPayerSelectionEnabled,
        )
        Button(onClick = viewModel::addExpense, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.add_expense_button))
        }
    }
}

@Composable
private fun LabeledCheckbox(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = checked, onValueChange = onCheckedChange, role = Role.Checkbox),
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Text(label)
    }
}
