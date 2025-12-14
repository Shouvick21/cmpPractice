package com.example.practicecmp1.post.locationManager

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri

actual class LocationManager(
    private val context: Context
) {
    actual fun openMap(
        lat: String,
        long: String,
        onComplete: (Boolean) -> Unit
    ) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = "geo:$lat,$long?q=$lat,$long".toUri()
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        val packageManeger = context.packageManager
        if (intent.resolveActivity(packageManeger) != null) {
            try {
                context.startActivity(intent)
                onComplete(true)
            } catch (e: Exception) {
                onComplete(false)
            }
        } else {
            onComplete(false)
        }

    }
}