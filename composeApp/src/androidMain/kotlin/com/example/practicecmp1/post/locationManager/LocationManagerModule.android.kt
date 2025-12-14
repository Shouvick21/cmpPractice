package com.example.practicecmp1.post.locationManager

import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

actual fun locationManagerModule() = module {
    factoryOf(::LocationManager)
}