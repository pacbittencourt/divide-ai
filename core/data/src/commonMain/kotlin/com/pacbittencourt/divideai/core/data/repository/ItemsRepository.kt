package com.pacbittencourt.divideai.core.data.repository

import com.pacbittencourt.divideai.core.model.Item
import kotlinx.coroutines.flow.Flow

interface ItemsRepository {
    suspend fun createItem(item: Item): Int

    suspend fun deleteItem(id: Int)

    fun getItems(splitId: Int): Flow<List<Item>>
}