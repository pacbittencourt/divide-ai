package br.com.pacbittencourt.divideai.core.domain

import com.pacbittencourt.divideai.core.model.Split

fun interface SaveSplitUseCase {
    suspend operator fun invoke(split: Split): Int
}