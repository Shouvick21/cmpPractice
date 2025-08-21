package com.example.practicecmp1

import androidx.compose.ui.window.ComposeUIViewController
import com.example.practicecmp1.core_di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }