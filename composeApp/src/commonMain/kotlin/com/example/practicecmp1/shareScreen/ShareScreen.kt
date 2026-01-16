package com.example.practicecmp1.shareScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SharedScreen1(onNext: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("SharedScreen Screen 1")
        Button(onClick = onNext) {
            Text("Go to SharedScreen 2")
        }
    }

}

@Composable
fun SharedScreen2(onNext: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("SharedScreen Screen 2")
        Button(onClick = onNext) {
            Text("Go to SharedScreen 3")
        }
    }
}

@Composable
fun SharedScreen3(onNext: () -> Unit ,) {
    Column(
        modifier = Modifier.fillMaxSize().background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text("SharedScreen Screen 3")
        Button(onClick = onNext) {
            Text("Go to SharedScreen 4")
        }
    }
}

@Composable
fun SharedScreen4(onNext: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("SharedScreen Screen 4")
        Button(onClick = onNext) {
            Text("Go to SharedScreen 5")
        }
    }
}

@Composable
fun SharedScreen5(onNext: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("SharedScreen Screen 5")
        Button(onClick = onNext) {
            Text("remove Shared All Screen")
        }
    }
}

@Preview
@Composable
private fun PreviewScreen() {
    SharedScreen5(onNext = {})
}