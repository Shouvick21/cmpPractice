package com.example.practicecmp1.post.locationManager

import platform.Foundation.NSURL
import platform.UIKit.UIApplication

actual class LocationManager {
    actual fun openMap(lat: String, long: String, onComplete: (Boolean) -> Unit) {
        val nsUrl = NSURL(string = "http://maps.apple.com/?q=$lat,$long")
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