package com.aziz.smartshop.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aziz.smartshop.auth.HomeScreen
import com.aziz.smartshop.auth.LoginScreen
import com.aziz.smartshop.auth.ProductCrudScreen
import kotlin.collections.List
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person



@Composable
fun NavGraph() {
    val navController = rememberNavController()

    var isLoggedIn by remember { mutableStateOf(false) }

    if (!isLoggedIn) {
        // Show Login first
        LoginScreen(
            onLoginSuccess = {
                isLoggedIn = true
            }
        )
    } else {
        // Show Main App with Bottom Navigation
        val bottomNavItems = listOf(Screen.Home, Screen.ProductCrud)

        Scaffold(
            bottomBar = { BottomNavigationBar(navController, bottomNavItems) }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Home.route) { HomeScreen(navController = navController) }
                composable(Screen.ProductCrud.route) { ProductCrudScreen(navController = navController) }
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    navController: NavHostController,
    items: List<Screen>
) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    NavigationBar {
        items.forEach { screen ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = when(screen) {
                            Screen.Home -> androidx.compose.material.icons.Icons.Default.Home
                            Screen.ProductCrud -> androidx.compose.material.icons.Icons.Default.List
                            else -> androidx.compose.material.icons.Icons.Default.Person
                        },
                        contentDescription = screen.title
                    )
                },
                label = { Text(screen.title) },
                selected = currentRoute == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
