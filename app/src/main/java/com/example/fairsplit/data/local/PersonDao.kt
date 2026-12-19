package com.example.fairsplit.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
abstract class PersonDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    protected abstract suspend fun insertKnownPerson(person: KnownPersonEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    protected abstract suspend fun insertParticipant(participant: ParticipantEntity): Long

    @Transaction
    open suspend fun register(name: String): Boolean {
        insertKnownPerson(KnownPersonEntity(name = name))
        return insertParticipant(ParticipantEntity(name = name)) != IGNORED_INSERT
    }

    @Query(
        """
        SELECT name FROM $KNOWN_PEOPLE_TABLE
        WHERE name LIKE :prefix || '%'
          AND name NOT IN (SELECT name FROM $PARTICIPANTS_TABLE)
        ORDER BY name
        LIMIT :limit
        """,
    )
    abstract fun searchKnownNames(prefix: String, limit: Int): Flow<List<String>>

    @Query("SELECT * FROM $PARTICIPANTS_TABLE ORDER BY name")
    abstract fun observeParticipants(): Flow<List<ParticipantEntity>>

    private companion object {
        const val IGNORED_INSERT = -1L
    }
}
