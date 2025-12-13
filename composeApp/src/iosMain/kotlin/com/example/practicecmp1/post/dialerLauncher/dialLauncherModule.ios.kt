package com.example.practicecmp1.post.dialerLauncher

import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

actual fun dialLauncherModule() = module {
    factoryOf(::DialerLauncher)
}