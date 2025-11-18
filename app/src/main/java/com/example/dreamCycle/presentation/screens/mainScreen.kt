package com.example.dreamCycle.presentation.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.NavController
import com.example.dreamCycle.presentation.screens.dashboard.DashboardScreen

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