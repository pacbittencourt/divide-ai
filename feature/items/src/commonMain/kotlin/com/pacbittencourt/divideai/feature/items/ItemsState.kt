package com.pacbittencourt.divideai.feature.items

import com.pacbittencourt.divideai.core.model.ItemSplit
import com.pacbittencourt.divideai.core.ui.UiState

data class ItemsState(
    val items: List<ItemSplit> = emptyList()
) : UiState