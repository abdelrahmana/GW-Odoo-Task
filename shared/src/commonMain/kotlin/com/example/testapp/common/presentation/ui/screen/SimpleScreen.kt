package com.example.testapp.common.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.crashlytics.FirebaseCrashlytics
import dev.gitlive.firebase.crashlytics.crashlytics

@Suppress("ktlint:standard:function-naming")
@Composable
fun SimpleScreen() {
    Firebase.crashlytics.log("Test log")
    Firebase.crashlytics.setCustomKey("test_key", "working")
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(
            onClick = {
                Firebase.crashlytics.recordException(Exception("Non-fatal exception: something went wrong!"))
            },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Record Non-Fatal Error")
        }

        Button(
            onClick = {
                throw RuntimeException("This is a forced fatal crash from KMP!dsadasds")
            }
        ) {
            Text("Force Fatal Crash")
        }
    }
}
