package com.pacbittencourt.divideai.feature.splitlist

import com.pacbittencourt.divideai.core.ui.UiState

data class SplitListUiState(
    val isLoading: Boolean = false,
    val itemList: List<SplitItemUi> = emptyList()
) : UiState