package com.example.smartlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.smartlist.presentation.navigation.SmartListNavHost
import com.example.smartlist.presentation.ui.splash.SplashScreen
import com.example.smartlist.presentation.ui.theme.SmartListTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartListTheme {
                AppRoot()
            }
        }
    }
}
