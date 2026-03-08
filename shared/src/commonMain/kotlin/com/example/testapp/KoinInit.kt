package com.example.testapp

import org.koin.core.context.startKoin
import org.koin.dsl.module

fun initKoin() {
    startKoin {
        modules(sharedModule)
    }
}

val sharedModule =
    module {
        // your DI bindings here
    }
