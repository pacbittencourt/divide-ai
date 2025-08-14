package com.pacbittencourt.divideai.feature.people

import com.pacbittencourt.divideai.core.ui.UiAction

sealed interface PeopleAction : UiAction {
    data class OnAddPeople(val name: String) : PeopleAction
    data class OnDeletePerson(val index: Int) : PeopleAction
}