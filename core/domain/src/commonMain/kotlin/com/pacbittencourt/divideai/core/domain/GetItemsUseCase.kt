package com.pacbittencourt.divideai.core.domain

import com.pacbittencourt.divideai.core.model.Item
import kotlinx.coroutines.flow.Flow

fun interface GetItemsUseCase {
    operator fun invoke(splitId: Int): Flow<List<Item>>
}