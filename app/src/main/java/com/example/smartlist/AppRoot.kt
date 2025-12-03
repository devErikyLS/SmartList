package com.example.smartlist

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.smartlist.presentation.navigation.SmartListNavHost
import com.example.smartlist.presentation.ui.splash.SplashScreen

@Composable
fun AppRoot() {
    var showSplash by remember { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen { showSplash = false }
    } else {
        SmartListNavHost()
    }
}
