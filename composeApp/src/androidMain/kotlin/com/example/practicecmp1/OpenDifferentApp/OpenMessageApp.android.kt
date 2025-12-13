package com.example.practicecmp1.OpenDifferentApp

import android.content.Context
import android.content.Intent
import android.net.Uri

actual class OpenMessageApp(
    private val context: Context
) {
    actual fun open(phoneNumber: String, text: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("smsto:$phoneNumber")
            putExtra("sms_body",text)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)

    }
}