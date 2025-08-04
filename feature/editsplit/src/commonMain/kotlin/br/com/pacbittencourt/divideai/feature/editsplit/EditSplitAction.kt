package br.com.pacbittencourt.divideai.feature.editsplit

import com.pacbittencourt.divideai.core.ui.UiAction

sealed interface EditSplitAction : UiAction {
    data class OnTitleChange(val title: String) : EditSplitAction
    data object OnSave : EditSplitAction
    data object OnBackClick : EditSplitAction
}