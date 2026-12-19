package com.example.fairsplit.ui.common

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

data class PersonRow(
    val id: Long,
    val name: String,
    val value: String? = null,
)

@Composable
fun PersonList(
    rows: List<PersonRow>,
    emptyMessage: String,
    modifier: Modifier = Modifier,
) {
    if (rows.isEmpty()) {
        Text(emptyMessage, style = MaterialTheme.typography.bodyMedium, modifier = modifier)
        return
    }
    LazyColumn(modifier = modifier) {
        items(rows, key = PersonRow::id) { row ->
            ListItem(
                headlineContent = { Text(row.name) },
                trailingContent = row.value?.let { value -> { Text(value) } },
            )
        }
    }
}
