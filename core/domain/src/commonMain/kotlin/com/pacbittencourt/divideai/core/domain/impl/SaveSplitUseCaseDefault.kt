package com.pacbittencourt.divideai.core.domain.impl

import com.pacbittencourt.divideai.core.data.repository.SplitRepository
import com.pacbittencourt.divideai.core.domain.SaveSplitUseCase
import com.pacbittencourt.divideai.core.model.Split
import kotlinx.coroutines.delay

internal class SaveSplitUseCaseDefault(
    private val splitRepository: SplitRepository
) : SaveSplitUseCase {
    override suspend fun invoke(split: Split): Int {
        val id = splitRepository.createSplit(split)
        delay(1000L)
        return id
    }
}