package com.example.fairsplit.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

internal const val KNOWN_PEOPLE_TABLE = "todasAsPessoas"
internal const val PARTICIPANTS_TABLE = "pessoaParaRatear"
internal const val EXPENSES_TABLE = "Despesas"

@Entity(tableName = KNOWN_PEOPLE_TABLE, indices = [Index(value = ["name"], unique = true)])
data class KnownPersonEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(collate = ColumnInfo.NOCASE) val name: String,
)

@Entity(tableName = PARTICIPANTS_TABLE, indices = [Index(value = ["name"], unique = true)])
data class ParticipantEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(collate = ColumnInfo.NOCASE) val name: String,
)

@Entity(
    tableName = EXPENSES_TABLE,
    foreignKeys = [
        ForeignKey(
            entity = ParticipantEntity::class,
            parentColumns = ["id"],
            childColumns = ["payerId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index(value = ["payerId"])],
)
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amountInCents: Long,
    val isShared: Boolean,
    val payerId: Long?,
)
