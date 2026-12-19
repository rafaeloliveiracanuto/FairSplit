package com.example.fairsplit.data.repository

import com.example.fairsplit.data.local.ParticipantEntity
import com.example.fairsplit.data.local.PersonDao
import com.example.fairsplit.data.local.toDomain
import com.example.fairsplit.domain.Participant
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PersonRepository(private val dao: PersonDao) {

    val participants: Flow<List<Participant>> =
        dao.observeParticipants().map { entities -> entities.map(ParticipantEntity::toDomain) }

    fun suggestNames(prefix: String): Flow<List<String>> =
        dao.searchKnownNames(prefix, SUGGESTION_LIMIT)

    suspend fun register(name: String): Boolean = dao.register(name)

    private companion object {
        const val SUGGESTION_LIMIT = 10
    }
}
