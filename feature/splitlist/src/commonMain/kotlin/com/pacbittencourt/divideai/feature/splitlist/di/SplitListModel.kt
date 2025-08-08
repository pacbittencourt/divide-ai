package com.pacbittencourt.divideai.feature.splitlist.di

import com.pacbittencourt.divideai.feature.splitlist.SplitListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val splitListModule = module {
    viewModelOf(::SplitListViewModel)
}
