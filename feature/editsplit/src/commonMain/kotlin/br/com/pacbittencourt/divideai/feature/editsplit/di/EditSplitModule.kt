package br.com.pacbittencourt.divideai.feature.editsplit.di

import br.com.pacbittencourt.divideai.feature.editsplit.EditSplitViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val editSplitModule = module {
    viewModelOf(::EditSplitViewModel)
}