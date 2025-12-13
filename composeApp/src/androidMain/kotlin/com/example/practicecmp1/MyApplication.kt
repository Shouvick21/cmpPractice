package com.example.practicecmp1

import android.app.Application
import android.content.Context

class MyApplication : Application() {
    init {
        instance = this

    }

    companion object {
        var instance: MyApplication? = null
        fun getContext(): Context {
            return instance!!.applicationContext
        }
    }


}