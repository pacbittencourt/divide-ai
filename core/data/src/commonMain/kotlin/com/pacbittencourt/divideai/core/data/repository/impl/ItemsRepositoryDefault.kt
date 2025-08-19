package com.pacbittencourt.divideai.core.data.repository.impl

import com.pacbittencourt.divideai.core.data.repository.ItemsRepository
import com.pacbittencourt.divideai.core.database.FakeDatabase
import com.pacbittencourt.divideai.core.model.Item
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ItemsRepositoryDefault(
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : ItemsRepository {
    override suspend fun createItem(item: Item): Int {
        TODO("Not yet implemented")
    }

    override suspend fun deleteItem(id: Int) {
        TODO("Not yet implemented")
    }

    override fun getItems(splitId: Int): Flow<List<Item>> {
        return flowOf(
            FakeDatabase.items
                .filter { itemEntity -> itemEntity.splitId == splitId }
                .map { entity -> Item(name = entity.name, price = entity.price) }
        )
    }
}