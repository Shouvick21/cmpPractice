package com.example.practicecmp1.post.locationManager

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
fun LocationScreen() {
    val locationManager = koinInject<LocationManager>()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = {
                locationManager.openMap(
                    lat = "12.94556767",
                    long ="77.62456767",
                    onComplete = {}
                )
            }
        ) {
            Text("show in map")
        }
    }
}