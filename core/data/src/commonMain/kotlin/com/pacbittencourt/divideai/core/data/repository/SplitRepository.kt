package com.pacbittencourt.divideai.core.data.repository

import com.pacbittencourt.divideai.core.model.Split
import kotlinx.coroutines.flow.Flow

interface SplitRepository {
    suspend fun createSplit(split: Split): Int

    fun getSplits(): Flow<List<Split>>
}