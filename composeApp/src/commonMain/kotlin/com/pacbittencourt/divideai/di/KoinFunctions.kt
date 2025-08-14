package com.pacbittencourt.divideai.di

import com.pacbittencourt.divideai.core.data.di.dataModule
import com.pacbittencourt.divideai.core.domain.di.domainModule
import com.pacbittencourt.divideai.feature.editsplit.di.editSplitModule
import com.pacbittencourt.divideai.feature.items.di.itemsModule
import com.pacbittencourt.divideai.feature.people.peopleModule
import com.pacbittencourt.divideai.feature.splitlist.di.splitListModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            editSplitModule,
            splitListModule,
            itemsModule,
            domainModule,
            dataModule,
            peopleModule
        )
    }
}
