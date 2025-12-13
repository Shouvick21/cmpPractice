package com.example.practicecmp1.post.dialerLauncher


expect class DialerLauncher {
    fun openDialApp(
        phoneNumber: String,
        onComplete: (Boolean) -> Unit
    )
}