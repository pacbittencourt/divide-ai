package com.pacbittencourt.divideai.core.domain

import com.pacbittencourt.divideai.core.model.Split
import kotlinx.coroutines.flow.Flow

fun interface GetSplitsUseCase {
    operator fun invoke(): Flow<List<Split>>
}