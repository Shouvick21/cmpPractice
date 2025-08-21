package com.example.practicecmp1.OpenDifferentApp

expect class OpenGmailApp {
    fun open(
        title : String,
        body : String,
        onComplete : (Boolean) -> Unit
    )
}