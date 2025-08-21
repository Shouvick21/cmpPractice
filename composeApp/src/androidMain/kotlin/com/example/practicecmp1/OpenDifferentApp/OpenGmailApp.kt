package com.example.practicecmp1.OpenDifferentApp

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.net.toUri

actual class OpenGmailApp(
    private val context: Context
) {
    actual fun open(title: String, body: String, onComplete: (Boolean) -> Unit) {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:") // only scheme here, no subject/body
                putExtra(Intent.EXTRA_EMAIL, arrayOf("bachharshouvick@gmail.com"))
                putExtra(Intent.EXTRA_SUBJECT, title)
                putExtra(Intent.EXTRA_TEXT, body)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            if (intent.resolveActivity(context.packageManager) != null) {
                context.startActivity(intent)
                onComplete(true)
            } else {
                onComplete(false)
            }
        } catch (e: Exception) {
            onComplete(false)
        }
    }
}