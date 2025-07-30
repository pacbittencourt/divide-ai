package br.com.pacbittencourt.divideai.feature.editsplit

import com.pacbittencourt.divideai.core.ui.BaseViewModel

class EditSplitViewModel : BaseViewModel<EditSplitAction, EditSplitUiState, EditSplitEffect>() {

    override fun createInitialState() = EditSplitUiState.Split()

    override fun handleAction(action: EditSplitAction) {
        when (action) {
            EditSplitAction.OnSave -> TODO()
            is EditSplitAction.OnTitleChange -> {
                setState {
                    (this as EditSplitUiState.Split).copy(title = action.description)
                }
            }
        }
    }
}