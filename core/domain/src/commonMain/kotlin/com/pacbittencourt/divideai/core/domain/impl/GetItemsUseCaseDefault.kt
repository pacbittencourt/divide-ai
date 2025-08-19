package com.pacbittencourt.divideai.core.domain.impl

import com.pacbittencourt.divideai.core.data.repository.ItemsRepository
import com.pacbittencourt.divideai.core.domain.GetItemsUseCase
import com.pacbittencourt.divideai.core.model.Item
import kotlinx.coroutines.flow.Flow

class GetItemsUseCaseDefault(
    private val itemsRepository: ItemsRepository
) : GetItemsUseCase {
    override fun invoke(splitId: Int): Flow<List<Item>> {
        return itemsRepository.getItems(splitId)
    }
}