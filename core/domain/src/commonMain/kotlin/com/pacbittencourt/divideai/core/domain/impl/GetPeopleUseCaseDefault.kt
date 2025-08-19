package com.pacbittencourt.divideai.core.domain.impl

import com.pacbittencourt.divideai.core.data.repository.PersonRepository
import com.pacbittencourt.divideai.core.domain.GetPeopleUseCase
import com.pacbittencourt.divideai.core.model.Person
import kotlinx.coroutines.flow.Flow

class GetPeopleUseCaseDefault(
    private val repository: PersonRepository
) : GetPeopleUseCase {
    override fun invoke(splitId: Int): Flow<List<Person>> {
        return repository.getPeople(splitId)
    }
}