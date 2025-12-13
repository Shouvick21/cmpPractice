package com.example.practicecmp1.OpenDifferentApp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.koin.compose.koinInject

@Composable
fun OpenGmailAppScreen() {
    val OpenGmailApp = koinInject<OpenGmailApp>()
    val openMessageApp = koinInject<OpenMessageApp>()
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {OpenGmailApp.open(
                title = "Testing",
                body = "Body for testing",
                onComplete = {

                }
            )}
        ){
            Text("Open Gmail")
        }
        Button(
            onClick = {openMessageApp.open(
                phoneNumber = "8481869295",
                text = "Testing"
            )}
        ){
            Text("Open Message App")
        }
    }

}