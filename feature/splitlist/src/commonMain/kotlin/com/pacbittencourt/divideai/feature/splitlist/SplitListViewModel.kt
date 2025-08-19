package com.pacbittencourt.divideai.feature.splitlist

import androidx.lifecycle.viewModelScope
import com.pacbittencourt.divideai.core.domain.GetSplitsUseCase
import com.pacbittencourt.divideai.core.ui.BaseViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class SplitListViewModel(
    private val getSplitsUseCase: GetSplitsUseCase
) : BaseViewModel<SplitListAction, SplitListUiState, SplitListEffect>() {

    override fun createInitialState(): SplitListUiState = SplitListUiState(isLoading = true)

    override fun observeData() {
        getSplitsUseCase().onEach { splits ->
            setState {
                copy(
                    isLoading = false,
                    itemList = splits.map { split -> SplitItemUi(id = split.id, name = split.title) })
            }
        }.launchIn(viewModelScope)
    }

    override fun handleAction(action: SplitListAction) {
        when (action) {
            else -> {}
        }
    }
}