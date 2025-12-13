package com.aziz.smartshop.navigation


sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
}
