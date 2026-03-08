package com.example.testapp

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

lateinit var rootViewController: UIViewController

@Suppress("ktlint:standard:function-naming")
fun MainViewController(): UIViewController {
    rootViewController =
        ComposeUIViewController {
            App()
        }

    return rootViewController
}
