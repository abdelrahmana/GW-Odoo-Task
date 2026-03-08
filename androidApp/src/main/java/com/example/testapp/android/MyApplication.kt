package com.example.testapp.android

import android.app.Application
import com.example.testapp.initKoin
import com.google.firebase.Firebase
import com.google.firebase.crashlytics.crashlytics

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
        Firebase.crashlytics.isCrashlyticsCollectionEnabled = true
    }
}
