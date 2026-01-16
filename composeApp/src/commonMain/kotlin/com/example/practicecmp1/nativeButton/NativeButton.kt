package com.example.practicecmp1.nativeButton

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun NativeButton(
    modifier: Modifier = Modifier,
    label : String,
    onClick : () -> Unit,
)

@Composable
expect fun NativeBottomSheet(
    isOpen: Boolean,
    isDismissable: Boolean = true,
    onDismiss: () -> Unit
)
