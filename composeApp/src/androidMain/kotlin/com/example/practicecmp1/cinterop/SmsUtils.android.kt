package com.example.practicecmp1.cinterop

import android.content.Intent
import androidx.core.content.ContextCompat.startActivity
import androidx.core.net.toUri
import com.example.practicecmp1.MyApplication
import java.lang.Exception

actual fun smsUtils(number: String, message: String) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = "smsto:$number".toUri()
        putExtra("sms_body",message)
        flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    val context = MyApplication.getContext()
//    if(intent.resolveActivity(context)){
//
//    }
    try {
        startActivity(context,intent,null)

    }catch (e : Exception){

    }
}