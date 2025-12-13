package com.example.practicecmp1.OpenDifferentApp

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual fun ProvideDifferentAppModule() = module {
        singleOf(::OpenGmailApp)
        singleOf(::OpenMessageApp)
}