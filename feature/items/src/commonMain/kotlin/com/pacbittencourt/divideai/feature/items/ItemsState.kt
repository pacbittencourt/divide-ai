package com.pacbittencourt.divideai.feature.items

import com.pacbittencourt.divideai.core.model.Item
import com.pacbittencourt.divideai.core.ui.UiState

data class ItemsState(
    val isLoading: Boolean = false,
    val items: List<Item> = emptyList()
) : UiState