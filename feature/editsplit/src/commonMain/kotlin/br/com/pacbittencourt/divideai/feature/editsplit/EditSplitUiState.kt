package br.com.pacbittencourt.divideai.feature.editsplit

import com.pacbittencourt.divideai.core.ui.UiState

data class EditSplitUiState(
    val isLoading: Boolean = false,
    val error: Boolean = false,
    val split: Split = Split()
) : UiState

data class Split(
    val title: String = ""
)