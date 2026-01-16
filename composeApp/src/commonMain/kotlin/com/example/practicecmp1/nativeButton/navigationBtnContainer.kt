package com.example.practicecmp1.nativeButton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NavigationButtonContainer() {
    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        var isSheetOpen by remember { mutableStateOf(false) }
        Spacer(modifier = Modifier.height(100.dp))
        NativeButton(
            label = "sharedButton",
            onClick = {
                isSheetOpen = !isSheetOpen
            }
        )
        Text(text = "Count ${isSheetOpen}")

        NativeBottomSheet(
            isOpen = isSheetOpen,
            isDismissable = true,
            onDismiss = { isSheetOpen = false }
        )
    }

}

