package com.example.practicecmp1.nativeButton

import androidx.compose.runtime.Composable
import platform.UIKit.UIViewController

interface NativeViewFactory {
    fun createButtonView(
        label : String,
        onClick : () -> Unit
    ) : UIViewController

    fun createBottomSheetHost(
        isOpen: Boolean,
//        isDismissable: Boolean,
//        onDismiss: () -> Unit
    ): UIViewController
}