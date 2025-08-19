package com.pacbittencourt.divideai.feature.people

import com.pacbittencourt.divideai.core.model.Person
import com.pacbittencourt.divideai.core.ui.UiState

data class PeopleState(
    val isLoading: Boolean = false,
    val people: List<Person> = emptyList()
) : UiState