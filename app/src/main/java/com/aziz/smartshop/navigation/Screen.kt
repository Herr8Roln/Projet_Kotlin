package com.aziz.smartshop.navigation


sealed class Screen(val route: String, val title: String) {
    object Login : Screen("login", "Login")
    object Home : Screen("home", "Home")
    object ProductCrud : Screen("product_crud", "Products")
}
