package com.example.practicecmp1.post.dialerLauncher

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri

actual class DialerLauncher(
    private val context: Context
) {
    actual fun openDialApp(
        phoneNumber: String,
        onComplete: (Boolean) -> Unit
    ) {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = "tel:$phoneNumber".toUri()
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        val packageManager = context.packageManager
        if (intent.resolveActivity(packageManager) != null) {
            try {
                context.startActivity(intent)
                onComplete(true)
            } catch (e: Exception) {
                println("exceptuion: ${e.message}")
                onComplete(false)
            }
        } else {
            println("exceptuion:")

            onComplete(false)
        }
    }
}