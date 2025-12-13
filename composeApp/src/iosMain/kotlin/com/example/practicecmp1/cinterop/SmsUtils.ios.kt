package com.example.practicecmp1.cinterop

import com.example.practicecmp1.sms.SmsHandler
import kotlinx.cinterop.ExperimentalForeignApi

//import com.example.practicecmp1.sms.SmsHandler
@OptIn(ExperimentalForeignApi::class)
actual fun smsUtils(number: String, message: String) {
    SmsHandler.sendSMSTo(number,message)
}