package com.example.practicecmp1.cmpNavigationDeepLinking

import kotlinx.serialization.Serializable

sealed class DeepLinkScreens {

    @Serializable
    data object List : DeepLinkScreens()

    @Serializable
    data class  Details(val id : Int) : DeepLinkScreens()
}