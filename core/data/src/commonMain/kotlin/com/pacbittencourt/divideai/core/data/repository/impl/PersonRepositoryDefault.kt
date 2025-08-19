package com.pacbittencourt.divideai.core.data.repository.impl

import com.pacbittencourt.divideai.core.data.repository.PersonRepository
import com.pacbittencourt.divideai.core.database.FakeDatabase
import com.pacbittencourt.divideai.core.model.Person
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class PersonRepositoryDefault : PersonRepository {
    override suspend fun createPerson(person: Person): Int {
        TODO("Not yet implemented")
    }

    override suspend fun deletePerson(id: Int) {
        TODO("Not yet implemented")
    }

    override fun getPeople(splitId: Int): Flow<List<Person>> {
        return flowOf(
            FakeDatabase.people
                .filter { entity -> entity.splitId == splitId }
                .map { entity -> Person(name = entity.name) }
        )
    }
}