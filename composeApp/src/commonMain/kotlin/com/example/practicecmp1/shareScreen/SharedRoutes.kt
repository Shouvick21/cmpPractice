package com.example.practicecmp1.shareScreen

import kotlinx.serialization.Serializable

@Serializable
sealed class SharedRoutes() {
    @Serializable
    data object SharedScreen1 : SharedRoutes()

    @Serializable
    data object SharedScreen2 : SharedRoutes()

    @Serializable
    data object SharedScreen3 : SharedRoutes()

    @Serializable
    data object SharedScreen4 : SharedRoutes()

    @Serializable
    data object SharedScreen5 : SharedRoutes()
}