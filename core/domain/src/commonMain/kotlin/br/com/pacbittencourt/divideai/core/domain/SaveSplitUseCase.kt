package br.com.pacbittencourt.divideai.core.domain

import br.com.pacbittencourt.divideai.core.domain.model.Split

fun interface SaveSplitUseCase {
    suspend operator fun invoke(split: Split): Int
}