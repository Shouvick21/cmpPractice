package com.example.practicecmp1.sharedViewModel

import com.demo1.practice.AndroidBasics.sharedViewModel.manualWay.SampleViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun sharedViewModelModule() = module {
    viewModelOf(::SampleViewModel)
}