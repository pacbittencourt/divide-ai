package com.pacbittencourt.divideai.core.data.repository

import com.pacbittencourt.divideai.core.model.Person
import kotlinx.coroutines.flow.Flow

interface PersonRepository {
    suspend fun createPerson(person: Person): Int

    suspend fun deletePerson(id: Int)

    fun getPeople(splitId: Int): Flow<List<Person>>
}