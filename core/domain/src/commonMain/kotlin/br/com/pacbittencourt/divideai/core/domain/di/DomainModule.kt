package br.com.pacbittencourt.divideai.core.domain.di

import br.com.pacbittencourt.divideai.core.domain.SaveSplitUseCase
import br.com.pacbittencourt.divideai.core.domain.impl.SaveSplitUseCaseDefault
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val domainModule = module {
    singleOf(::SaveSplitUseCaseDefault).bind<SaveSplitUseCase>()
}