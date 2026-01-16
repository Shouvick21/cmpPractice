package com.example.practicecmp1.nativeButton

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.UIKitViewController
import com.example.practicecmp1.localNativeViewFactory

@Composable
actual fun NativeButton(
    modifier: Modifier,
    label: String,
    onClick: () -> Unit
) {
    val factory = localNativeViewFactory.current

    UIKitViewController(
        modifier = modifier.width(100.dp).height(50.dp),
        factory = {
            factory.createButtonView(
                label = label,
                onClick = onClick
            )
        }
    )
}



@Composable
actual fun NativeBottomSheet(
    isOpen: Boolean,
    isDismissable: Boolean,
    onDismiss: () -> Unit
) {
    val factory = localNativeViewFactory.current

    UIKitViewController(
        modifier = Modifier.fillMaxSize(),
        factory = {
            factory.createBottomSheetHost(
isOpen
            )
        },

    )
}

