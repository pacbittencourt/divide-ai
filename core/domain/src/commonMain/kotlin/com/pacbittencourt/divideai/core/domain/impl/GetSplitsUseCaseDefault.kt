package com.pacbittencourt.divideai.core.domain.impl

import com.pacbittencourt.divideai.core.domain.GetSplitsUseCase
import com.pacbittencourt.divideai.core.data.repository.SplitRepository
import com.pacbittencourt.divideai.core.model.Split
import kotlinx.coroutines.flow.Flow

class GetSplitsUseCaseDefault(
    private val repository: SplitRepository
) : GetSplitsUseCase {
    override fun invoke(): Flow<List<Split>> {
        return repository.getSplits()
    }
}