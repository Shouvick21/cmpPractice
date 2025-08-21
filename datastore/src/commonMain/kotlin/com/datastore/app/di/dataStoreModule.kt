package com.datastore.app.di

import com.datastore.app.secure.SecureStore
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module


expect fun dataStoreModule() : Module

fun secureStoreModule()  = module {
    singleOf(::SecureStore)
}