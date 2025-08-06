package com.pacbittencourt.divideai.core.data.di

import com.pacbittencourt.divideai.core.data.repository.SplitRepository
import com.pacbittencourt.divideai.core.data.repository.impl.SplitRepositoryDefault
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataModule = module {
    singleOf<SplitRepository>(::SplitRepositoryDefault)
}