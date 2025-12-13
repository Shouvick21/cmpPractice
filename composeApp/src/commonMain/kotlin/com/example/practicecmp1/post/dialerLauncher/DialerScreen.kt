package com.example.practicecmp1.post.dialerLauncher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.koinInject

@Composable
fun DialerScreen() {
    val dialerLauncher = koinInject<DialerLauncher>()
    val number = remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = number.value,
            onValueChange = { number.value = it }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                dialerLauncher.openDialApp(
                    phoneNumber = number.value,
                    onComplete = {
                        if (it) {
                            println("Success")
                            // Handle success
                        } else {
                            println("failed")

                            // Handle failure
                        }
                    }
                )
            }
        ) {
            Text("Call")
        }
    }
}