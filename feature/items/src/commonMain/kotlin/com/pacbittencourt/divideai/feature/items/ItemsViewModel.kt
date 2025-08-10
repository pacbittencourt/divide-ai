package com.pacbittencourt.divideai.feature.items

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.pacbittencourt.divideai.core.model.ItemSplit
import com.pacbittencourt.divideai.core.ui.BaseViewModel

class ItemsViewModel : BaseViewModel<ItemsAction, ItemsState, ItemsEffect>() {

    var item by mutableStateOf(ItemSplit())
        private set

    override fun createInitialState(): ItemsState = ItemsState()

    override fun handleAction(action: ItemsAction) {
        when (action) {
            is ItemsAction.OnNameChange -> {
                item = item.copy(name = action.name)
            }

            is ItemsAction.OnPriceChange -> {
                if (action.price.isNotEmpty()) {
                    if (action.price.length < 8) {
                        val price = action.price.toInt()
                        item = item.copy(priceStr = price.toString())
                    }
                } else {
                    item = item.copy(priceStr = "")
                }
            }

            ItemsAction.OnAddItem -> {
                addItemToSplit()
            }

            is ItemsAction.OnDeleteItem -> {
                deleteItemFromSplit(action.index)
            }
        }
    }

    private fun addItemToSplit() {
        if (item.name.isNotEmpty() && item.priceStr.isNotEmpty()) {
            setState {
                val items = items.toMutableList()
                item = item.copy(price = item.priceStr.filter { it.isDigit() }.toInt())
                items.add(item)
                copy(items = items)
            }
            item = ItemSplit()
        }
    }

    private fun deleteItemFromSplit(itemIndex: Int) {
        setState {
            val items = items.toMutableList()
            items.removeAt(itemIndex)
            copy(items = items)
        }
    }
}