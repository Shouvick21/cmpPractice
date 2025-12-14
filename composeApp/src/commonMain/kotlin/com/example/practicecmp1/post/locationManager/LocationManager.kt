package com.example.practicecmp1.post.locationManager

expect class LocationManager {
    fun openMap(
        lat: String,
        long: String,
        onComplete : (Boolean) -> Unit
    )

}