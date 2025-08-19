package com.pacbittencourt.divideai.core.data.repository.impl

import com.pacbittencourt.divideai.core.data.repository.SplitRepository
import com.pacbittencourt.divideai.core.database.FakeDatabase
import com.pacbittencourt.divideai.core.database.model.SplitEntity
import com.pacbittencourt.divideai.core.model.Split
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.withContext

class SplitRepositoryDefault(
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : SplitRepository {
    override suspend fun createSplit(split: Split): Int {
        return withContext(ioDispatcher) {
            val id = FakeDatabase.splits.size
            FakeDatabase.splits.add(SplitEntity(id = id, title = split.title))
            return@withContext id
        }
    }

    override fun getSplits(): Flow<List<Split>> {
        return flowOf(FakeDatabase.splits.map { entity ->
            Split(
                id = entity.id,
                title = entity.title
            )
        })
    }
}