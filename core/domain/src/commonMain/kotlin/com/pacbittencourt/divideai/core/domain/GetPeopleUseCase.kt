package com.pacbittencourt.divideai.core.domain

import com.pacbittencourt.divideai.core.model.Person
import kotlinx.coroutines.flow.Flow

fun interface GetPeopleUseCase {
    operator fun invoke(splitId: Int): Flow<List<Person>>
}