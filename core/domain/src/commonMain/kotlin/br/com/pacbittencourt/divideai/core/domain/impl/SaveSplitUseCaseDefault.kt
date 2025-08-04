package br.com.pacbittencourt.divideai.core.domain.impl

import br.com.pacbittencourt.divideai.core.domain.SaveSplitUseCase
import br.com.pacbittencourt.divideai.core.domain.model.Split
import kotlinx.coroutines.delay

internal class SaveSplitUseCaseDefault : SaveSplitUseCase {
    override suspend fun invoke(split: Split): Int {
        delay(1000L)
        return 1
    }
}