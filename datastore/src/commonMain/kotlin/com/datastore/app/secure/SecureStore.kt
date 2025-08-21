package com.datastore.app.secure

import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.Settings
import com.russhwolf.settings.serialization.decodeValue
import com.russhwolf.settings.serialization.encodeValue
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer

class SecureStore(
    private val settings: Settings
) {
    fun putString(key: String, value: String) {
        settings.putString(key, value)
    }

    fun getString(key: String, defaultValue: String) =
        settings.getStringOrNull(key) ?: defaultValue

    fun putBoolean(key: String, value: Boolean) {
        settings.putBoolean(key, value)
    }

    fun getBoolean(key: String, defaultValue: Boolean) = settings.getBoolean(key, defaultValue)


    fun remove(key: String) = settings.remove(key)
    fun clear() = settings.clear()

    @OptIn(ExperimentalSerializationApi::class, ExperimentalSettingsApi::class)
    fun <T> putObject(key: String, value: T, serializer: KSerializer<T>) {
        settings.encodeValue(serializer, key, value)
    }

    @OptIn(ExperimentalSerializationApi::class, ExperimentalSettingsApi::class)
    fun <T> getObject(key: String, defaultValue: T, serializer: KSerializer<T>): T {
        return settings.decodeValue(serializer, key, defaultValue)
    }

}