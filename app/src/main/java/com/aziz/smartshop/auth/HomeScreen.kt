package com.aziz.smartshop.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "SmartShop",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Product Management System",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = """
SmartShop is an Android application developed using Jetpack Compose and Firebase.

The application allows authenticated users to manage products efficiently through a simple and intuitive interface.

Main features include:
• Secure authentication using Firebase Email/Password
• Product creation, update, deletion, and listing (CRUD)
• Real-time data storage with Firebase Firestore
• Modern UI built with Jetpack Compose
• Clean architecture with separation of UI, Auth, and Data layers

This project demonstrates modern Android development practices and cloud-based backend integration.
                """.trimIndent(),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
