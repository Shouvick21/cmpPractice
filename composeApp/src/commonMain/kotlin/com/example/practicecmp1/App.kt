package com.example.practicecmp1

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.datastore.app.dataStore.DataStoreScreen
import com.example.practicecmp1.OpenDifferentApp.OpenGmailAppScreen
import com.example.practicecmp1.mokoPermission.PermissionScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
//    DataStoreScreen()
//    PermissionScreen()
    OpenGmailAppScreen()
}


