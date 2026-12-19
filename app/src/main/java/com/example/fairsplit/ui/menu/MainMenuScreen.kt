package com.example.fairsplit.ui.menu

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.fairsplit.R
import com.example.fairsplit.ui.common.FairSplitScaffold

@Composable
fun MainMenuScreen(
    onRegisterPeople: () -> Unit,
    onAddExpenses: () -> Unit,
    onSplitBill: () -> Unit,
) {
    FairSplitScaffold(
        title = stringResource(R.string.app_name),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
    ) {
        MenuButton(R.string.menu_register_people, onRegisterPeople)
        MenuButton(R.string.menu_add_expenses, onAddExpenses)
        MenuButton(R.string.menu_split_bill, onSplitBill)
    }
}

@Composable
private fun MenuButton(@StringRes labelRes: Int, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(labelRes))
    }
}
