package com.example.practicecmp1.OpenDifferentApp

import platform.Foundation.NSURL
import platform.UIKit.UIApplication

actual class OpenGmailApp {
    actual fun open(title: String, body: String, onComplete: (Boolean) -> Unit) {
        val emailUrl = "mailto:bachharshouvick@gmail.com?subject=$title&body=$body"

        val url = NSURL(string = emailUrl)
        UIApplication.Companion.sharedApplication.openURL(
            url = url,
            options = emptyMap<Any? ,Any?>(),
            completionHandler = {completed ->
            onComplete(completed)
            }
        )
    }
}