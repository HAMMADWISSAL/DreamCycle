package com.example.dreamcycle.presentation.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.dreamcycle.presentation.screens.dashboard.DashboardScreen

@Composable
fun MainScreen(navController: NavController) {
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf("Tableau de bord", "Objectifs", "Conseils", "Profil")

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = {
                            // Add icons here
                            Icon(
                                imageVector = when(index) {
                                    0 -> Icons.Default.Home
                                    1 -> Icons.Default.Star
                                    2 -> Icons.Default.Info
                                    else -> Icons.Default.Person
                                },
                                contentDescription = item
                            )
                        },
                        label = { Text(item) },
                        selected = selectedItem == index,
                        onClick = { selectedItem = index }
                    )
                }
            }
        }
    ) { paddingValues ->
        when (selectedItem) {
            0 -> DashboardScreen(Modifier.padding(paddingValues))
            // Add other screens here
            else -> DashboardScreen(Modifier.padding(paddingValues))
        }
    }
}