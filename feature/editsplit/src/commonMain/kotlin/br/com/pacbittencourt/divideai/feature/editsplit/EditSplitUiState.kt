package br.com.pacbittencourt.divideai.feature.editsplit

import com.pacbittencourt.divideai.core.ui.UiState

sealed interface EditSplitUiState : UiState {
    data object Loading : EditSplitUiState
    data class Split(
        val title: String = ""
    ): EditSplitUiState
}