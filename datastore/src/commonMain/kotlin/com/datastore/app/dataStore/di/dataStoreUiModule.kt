package com.datastore.app.dataStore.di

import com.datastore.app.dataStore.DataStoreViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun dataStoreUiModule() = module {
    viewModelOf(::DataStoreViewModel)
}