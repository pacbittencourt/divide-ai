package com.pacbittencourt.divideai.feature.items

import com.pacbittencourt.divideai.core.ui.UiAction

sealed interface ItemsAction : UiAction {
    data class OnNameChange(val name: String) : ItemsAction
    data class OnPriceChange(val price: String) : ItemsAction
    data object OnAddItem : ItemsAction
    data class OnDeleteItem(val index: Int) : ItemsAction
}