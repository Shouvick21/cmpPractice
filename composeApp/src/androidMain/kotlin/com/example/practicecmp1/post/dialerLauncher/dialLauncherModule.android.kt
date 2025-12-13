package com.example.practicecmp1.post.dialerLauncher

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual fun dialLauncherModule() = module {
    singleOf(::DialerLauncher)
}