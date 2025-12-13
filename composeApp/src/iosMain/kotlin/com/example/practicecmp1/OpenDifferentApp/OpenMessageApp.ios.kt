package com.example.practicecmp1.OpenDifferentApp

import platform.Foundation.NSURL
import platform.UIKit.UIApplication

actual class OpenMessageApp {
    actual fun open(phoneNumber: String, text: String) {
        val smsUrl = "sms:$phoneNumber?body=$text"
        val url = NSURL(string = smsUrl)
        UIApplication.sharedApplication.openURL(
            url = url,
            options = mapOf<Any?, Any?>(),
            completionHandler = {successs ->}
        )
    }
}