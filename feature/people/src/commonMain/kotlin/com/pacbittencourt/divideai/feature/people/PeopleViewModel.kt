package com.pacbittencourt.divideai.feature.people

import com.pacbittencourt.divideai.core.model.Person
import com.pacbittencourt.divideai.core.ui.BaseViewModel

class PeopleViewModel : BaseViewModel<PeopleAction, PeopleState, PeopleEffect>() {
    override fun handleAction(action: PeopleAction) {
        when (action) {
            is PeopleAction.OnAddPeople -> {
                if (action.name.isNotEmpty()) {
                    setState {
                        val people = people.toMutableList()
                        people.add(Person(action.name))
                        copy(people = people)
                    }
                }
            }

            is PeopleAction.OnDeletePerson -> {
                setState {
                    val people = people.toMutableList()
                    people.removeAt(action.index)
                    copy(people = people)
                }
            }
        }
    }

    override fun createInitialState(): PeopleState = PeopleState()
}