package com.example.practicecmp1.nativeAndroid

import androidx.compose.runtime.Composable
import com.example.practicecmp1.shareScreen.SharedNavigation

@Composable
fun SharedFeatureEntry(
    onExitSharedScreen: () -> Unit
) {
    SharedNavigation(onExitSharedScreen = onExitSharedScreen)
}
