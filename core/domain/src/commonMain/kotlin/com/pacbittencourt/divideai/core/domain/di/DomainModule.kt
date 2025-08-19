package com.pacbittencourt.divideai.core.domain.di

import com.pacbittencourt.divideai.core.domain.GetItemsUseCase
import com.pacbittencourt.divideai.core.domain.GetPeopleUseCase
import com.pacbittencourt.divideai.core.domain.GetSplitsUseCase
import com.pacbittencourt.divideai.core.domain.SaveSplitUseCase
import com.pacbittencourt.divideai.core.domain.impl.GetItemsUseCaseDefault
import com.pacbittencourt.divideai.core.domain.impl.GetPeopleUseCaseDefault
import com.pacbittencourt.divideai.core.domain.impl.GetSplitsUseCaseDefault
import com.pacbittencourt.divideai.core.domain.impl.SaveSplitUseCaseDefault
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val domainModule = module {
    singleOf(::SaveSplitUseCaseDefault).bind<SaveSplitUseCase>()
    singleOf(::GetSplitsUseCaseDefault).bind<GetSplitsUseCase>()
    singleOf(::GetItemsUseCaseDefault).bind<GetItemsUseCase>()
    singleOf(::GetPeopleUseCaseDefault).bind<GetPeopleUseCase>()
}
