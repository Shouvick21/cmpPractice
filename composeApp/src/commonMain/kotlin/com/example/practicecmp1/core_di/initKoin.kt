package com.example.practicecmp1.core_di

import com.datastore.app.dataStore.di.dataStoreUiModule
import com.datastore.app.di.dataStoreModule
import com.datastore.app.di.secureStoreModule
import com.example.practicecmp1.OpenDifferentApp.ProvideDifferentAppModule
import com.example.practicecmp1.post.dialerLauncher.dialLauncherModule
import com.example.practicecmp1.post.locationManager.locationManagerModule
import com.example.practicecmp1.sharedViewModel.sharedViewModelModule
import org.koin.core.module.Module
import org.koin.dsl.KoinConfiguration
import org.koin.dsl.koinConfiguration


fun createKoinConfiguration(): KoinConfiguration {
    return koinConfiguration {
        modules(
            allModule()
        )
    }
}

fun allModule(): List<Module> {
    return listOf<Module>(
        secureStoreModule(),
        dataStoreModule(),
        dataStoreUiModule(),
        ProvideDifferentAppModule(),
        sharedViewModelModule(),

        // post
        dialLauncherModule(),
        locationManagerModule()
    )

}