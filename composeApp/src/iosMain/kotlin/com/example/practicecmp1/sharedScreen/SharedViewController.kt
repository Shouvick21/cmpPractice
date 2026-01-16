package com.example.practicecmp1.sharedScreen

import androidx.compose.ui.window.ComposeUIViewController
import com.example.practicecmp1.shareScreen.SharedNavigation
import platform.UIKit.UIViewController

fun SharedViewController(
    onExitSharedScreen: () -> Unit
): UIViewController =
    ComposeUIViewController {
        SharedNavigation(onExitSharedScreen = onExitSharedScreen)
    }
