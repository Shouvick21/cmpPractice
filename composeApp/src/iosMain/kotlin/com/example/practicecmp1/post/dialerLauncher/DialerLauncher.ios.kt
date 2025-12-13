package com.example.practicecmp1.post.dialerLauncher

import platform.Foundation.NSURL
import platform.UIKit.UIApplication

actual class DialerLauncher {
    actual fun openDialApp(
        phoneNumber: String,
        onComplete: (Boolean) -> Unit
    ) {
        val nsUrl = NSURL(string = "tel:$phoneNumber")
        if (UIApplication.sharedApplication.canOpenURL(nsUrl)) {
            UIApplication.sharedApplication.openURL(
                nsUrl,
                options = emptyMap<Any?, Any?>(),
                completionHandler = { completed ->
                    onComplete(completed)
                }
            )
        } else {
            onComplete(false)
        }
    }
}