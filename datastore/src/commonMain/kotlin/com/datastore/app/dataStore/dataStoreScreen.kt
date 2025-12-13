package com.datastore.app.dataStore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datastore.app.dataStore.di.dataStoreUiModule
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplicationPreview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DataStoreScreen() {
    var textState by remember { mutableStateOf("") }
    var outputValue by remember { mutableStateOf("") }
    val viewmodel = koinViewModel<DataStoreViewModel>()
    var profileDetails by remember { mutableStateOf<ProfileDetails?>(null) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = textState,
            onValueChange = {
                textState = it
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    viewmodel.setValue(key = "example", value = textState)
                },
            ) {
                Text("set String Value")
            }
            Button(
                onClick = {
                    viewmodel.getValue(key = "example") {
                        outputValue = it
                    }
                },
            ) {
                Text("retrive text")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "value is -> $outputValue"
        )
        Spacer(modifier = Modifier.height(20.dp))

        Text("jsonObject Related operation")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    viewmodel.setJsonObject("profileDetails")
                },
            ) {
                Text("set json object")
            }
            Button(
                onClick = {
                    viewmodel.getJsonObject("profileDetails") { profile ->
                        println("L83 -> $profile")
                        profileDetails = profile
                    }
                },
            ) {
                Text("retrive text")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        profileDetails?.let {
            Text("name is ${it.name} , age is ${it.age}")
        }

        Button(
            onClick = {
                viewmodel.clearAll()
            },
        ) {
            Text("clear all")
        }

    }
}