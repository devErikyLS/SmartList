package com.example.smartlist.presentation.navigation

sealed class Routes(val route: String) {
    object Lists : Routes("lists")
    object Items : Routes("items")
}
