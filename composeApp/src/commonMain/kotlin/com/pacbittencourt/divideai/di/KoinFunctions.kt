package com.pacbittencourt.divideai.di

import br.com.pacbittencourt.divideai.core.domain.di.domainModule
import br.com.pacbittencourt.divideai.feature.editsplit.di.editSplitModule
import com.pacbittencourt.divideai.core.data.di.dataModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(editSplitModule, domainModule, dataModule)
    }
}
