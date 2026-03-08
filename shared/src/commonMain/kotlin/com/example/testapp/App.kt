package com.example.testapp

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.common.presentation.ui.theme.AppTheme
import com.example.testapp.common.data.FirstScreenDestination
import com.example.testapp.common.presentation.ui.screen.SimpleScreen
import org.koin.compose.KoinContext

@Composable
fun App() {
    KoinContext {
        AppTheme {
            Surface(
                color = Color.Transparent,
            ) {
                val navController: NavHostController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = FirstScreenDestination,
                ) {
                    composable<FirstScreenDestination> {
                        SimpleScreen()
                    }
                }
            }
        }
    }
}
