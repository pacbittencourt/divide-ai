package com.pacbittencourt.divideai.feature.items.di

import com.pacbittencourt.divideai.feature.items.ItemsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val itemsModule = module {
    viewModelOf(::ItemsViewModel)
}