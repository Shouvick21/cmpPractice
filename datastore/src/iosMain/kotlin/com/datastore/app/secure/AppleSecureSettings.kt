package com.datastore.app.secure

import com.russhwolf.settings.ExperimentalSettingsImplementation
import com.russhwolf.settings.KeychainSettings
import com.russhwolf.settings.Settings

@OptIn(ExperimentalSettingsImplementation::class)
fun appleSecureSettings() : Settings {
    return KeychainSettings(service = "com.example.practicecmp1.PracticeCmp1")
}