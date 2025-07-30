package br.com.pacbittencourt.divideai.feature.editsplit

import com.pacbittencourt.divideai.core.ui.UiAction

sealed interface EditSplitAction : UiAction {
    data class OnTitleChange(val description: String) : EditSplitAction
    data object OnSave : EditSplitAction
}