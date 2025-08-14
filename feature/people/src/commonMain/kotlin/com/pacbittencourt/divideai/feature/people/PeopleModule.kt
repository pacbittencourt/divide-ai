package com.pacbittencourt.divideai.feature.people

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val peopleModule = module {
    viewModelOf(::PeopleViewModel)
}