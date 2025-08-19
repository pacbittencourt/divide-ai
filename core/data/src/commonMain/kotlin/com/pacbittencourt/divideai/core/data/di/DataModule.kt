package com.pacbittencourt.divideai.core.data.di

import com.pacbittencourt.divideai.core.data.repository.ItemsRepository
import com.pacbittencourt.divideai.core.data.repository.PersonRepository
import com.pacbittencourt.divideai.core.data.repository.SplitRepository
import com.pacbittencourt.divideai.core.data.repository.impl.ItemsRepositoryDefault
import com.pacbittencourt.divideai.core.data.repository.impl.PersonRepositoryDefault
import com.pacbittencourt.divideai.core.data.repository.impl.SplitRepositoryDefault
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataModule = module {
    singleOf<SplitRepository>(::SplitRepositoryDefault)
    singleOf<ItemsRepository>(::ItemsRepositoryDefault)
    singleOf<PersonRepository>(::PersonRepositoryDefault)
}