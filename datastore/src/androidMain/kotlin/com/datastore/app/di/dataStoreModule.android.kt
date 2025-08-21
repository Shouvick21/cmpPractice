package com.datastore.app.di

import com.datastore.app.secure.createEncryptedSettings
import com.russhwolf.settings.Settings
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual fun dataStoreModule() = module {
    singleOf(::createEncryptedSettings).bind<Settings>()
}