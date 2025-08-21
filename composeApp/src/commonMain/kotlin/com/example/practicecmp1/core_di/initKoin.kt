package com.example.practicecmp1.core_di

import com.datastore.app.dataStore.di.dataStoreUiModule
import com.datastore.app.di.dataStoreModule
import com.datastore.app.di.secureStoreModule
import com.example.practicecmp1.OpenDifferentApp.ProvideOpenGmailApp
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.dsl.KoinConfiguration
import org.koin.dsl.koinConfiguration


fun createKoinConfiguration()  : KoinConfiguration{
    return koinConfiguration {
        modules(
            secureStoreModule(),
            dataStoreModule(),
            dataStoreUiModule(),
                    ProvideOpenGmailApp()
        )
    }
}