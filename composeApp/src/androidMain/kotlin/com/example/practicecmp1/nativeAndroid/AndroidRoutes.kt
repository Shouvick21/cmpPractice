package com.example.practicecmp1.nativeAndroid

import kotlinx.serialization.Serializable

@Serializable

sealed class AndroidRoutes() {
    @Serializable
    data object Screen1 : AndroidRoutes()

    @Serializable
    data object Screen2 : AndroidRoutes()

    @Serializable
    data object Screen3 : AndroidRoutes()

    @Serializable
    data object Screen4 : AndroidRoutes()

    @Serializable
    data object Screen5 : AndroidRoutes()

    @Serializable
    data object SharedScreenEntry : AndroidRoutes()


//
}