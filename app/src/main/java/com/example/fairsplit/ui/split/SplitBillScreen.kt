package com.example.fairsplit.ui.split

import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fairsplit.R
import com.example.fairsplit.ui.common.AppViewModelProvider
import com.example.fairsplit.ui.common.FairSplitScaffold
import com.example.fairsplit.ui.common.PersonList

@Composable
fun SplitBillScreen(
    onBack: () -> Unit,
    viewModel: SplitBillViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    FairSplitScaffold(title = stringResource(R.string.menu_split_bill), onBack = onBack) {
        PersonList(
            rows = uiState.shares,
            emptyMessage = stringResource(R.string.no_split),
            modifier = Modifier.weight(1f),
        )
        HorizontalDivider()
        Text(
            text = stringResource(R.string.split_total, uiState.total),
            style = MaterialTheme.typography.titleMedium,
        )
    }
}
