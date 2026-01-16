package com.example.practicecmp1

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.window.ComposeUIViewController
import com.example.practicecmp1.nativeButton.NativeViewFactory

val localNativeViewFactory = staticCompositionLocalOf<NativeViewFactory> {
    error("error")
}

fun MainViewController(
    nativeViewFactory: NativeViewFactory
) = ComposeUIViewController {
    CompositionLocalProvider(localNativeViewFactory provides nativeViewFactory) {
        App()

    }
}