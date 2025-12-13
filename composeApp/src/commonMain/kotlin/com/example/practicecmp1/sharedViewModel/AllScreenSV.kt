package com.demo1.practice.AndroidBasics.sharedViewModel.manualWay

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun FirstScreenSv(viewModel: SampleViewModel, nextScreen: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Screen1 ")
        OutlinedTextField(
            value = viewModel.name.value,
            onValueChange = {
                viewModel.updateName(it)
            },
        )
        Button(onClick =nextScreen) {Text("Go to Next Screen") }
    }
}

@Composable
fun SecondScreenSv(viewModel: SampleViewModel,nextScreen: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Screen2 ")

        OutlinedTextField(
            value = viewModel.name.value,
            onValueChange = {
                viewModel.updateName(it)
            },
        )
        Button(onClick =nextScreen) {Text("Go to Next Screen") }
    }
}

@Composable
fun ThirdScreenSv(viewModel: SampleViewModel,nextScreen: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Screen3 ")
        OutlinedTextField(
            value = viewModel.name.value,
            onValueChange = {
                viewModel.updateName(it)
            },
        )
        Button(onClick =nextScreen) {Text("Go to Next Screen") }
    }
}