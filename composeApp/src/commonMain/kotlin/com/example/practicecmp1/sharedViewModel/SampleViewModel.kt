package com.demo1.practice.AndroidBasics.sharedViewModel.manualWay

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class SampleViewModel : ViewModel() {
    var name  = mutableStateOf("")
        private set
    var count = mutableStateOf(0)
        private set
    fun updateName(newName: String) {
        name.value = newName
    }
    fun updateCount(newValue : Int ){
        count.value = newValue
    }
}