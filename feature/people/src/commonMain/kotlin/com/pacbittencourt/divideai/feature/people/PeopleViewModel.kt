package com.pacbittencourt.divideai.feature.people

import androidx.lifecycle.viewModelScope
import com.pacbittencourt.divideai.core.domain.GetPeopleUseCase
import com.pacbittencourt.divideai.core.model.Person
import com.pacbittencourt.divideai.core.ui.BaseViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class PeopleViewModel(
    private val splitId: Int,
    private val getPeopleUseCase: GetPeopleUseCase
) : BaseViewModel<PeopleAction, PeopleState, PeopleEffect>() {

    override fun observeData() {
        getPeopleUseCase(splitId = splitId).onEach { people ->
            setState {
                copy(isLoading = false, people = people)
            }
        }.launchIn(viewModelScope)
    }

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