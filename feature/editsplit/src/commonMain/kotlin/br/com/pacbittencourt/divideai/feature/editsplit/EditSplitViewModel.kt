package br.com.pacbittencourt.divideai.feature.editsplit

import androidx.lifecycle.viewModelScope
import br.com.pacbittencourt.divideai.core.domain.SaveSplitUseCase
import br.com.pacbittencourt.divideai.core.domain.model.Split
import com.pacbittencourt.divideai.core.ui.BaseViewModel
import kotlinx.coroutines.launch

class EditSplitViewModel(
    private val saveSplitUseCase: SaveSplitUseCase
) : BaseViewModel<EditSplitAction, EditSplitUiState, EditSplitEffect>() {

    override fun createInitialState() = EditSplitUiState()

    override fun handleAction(action: EditSplitAction) {
        when (action) {
            EditSplitAction.OnSave -> {
                saveSplit()
            }

            is EditSplitAction.OnTitleChange -> {
                setState {
                    copy(split = split.copy(title = action.title))
                }
            }

            EditSplitAction.OnBackClick -> {
                setEffect { EditSplitEffect.NavigateUp }
            }
        }
    }

    private fun saveSplit() {
        viewModelScope.launch {
            setState { copy(isLoading = true) }
            runCatching {
                val splitUi = state.value.split
                val split = Split(
                    title = splitUi.title
                )
                saveSplitUseCase(split)
            }.onSuccess {
                setEffect { EditSplitEffect.NavigateToSplitDetails(it) }
            }.onFailure {
                setState { copy(isLoading = false, error = true) }
            }
        }
    }
}