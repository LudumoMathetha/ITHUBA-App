package com.example.ithuba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ithuba.ui.theme.ITHUBATheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ithuba.ui.screens.*

/**
 * MainActivity - This is the main container for the app after logging in.
 * I'm using Jetpack Compose and Navigation here for a modern feel.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // For full screen layout
        setContent {
            ITHUBATheme {
                MainScreen()
            }
        }
    }
}

/**
 * MainScreen Composable - This handles the Bottom Navigation and Screen switching.
 */
@Composable
fun MainScreen() {
    val navController = rememberNavController() // Needed for navigating between screens
    val viewModel: BudgetViewModel = viewModel()
    
    Scaffold(
        bottomBar = {
            // My bottom navigation bar so users can switch between Home, Add, and History
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("dashboard") },
                    icon = { Text("🏠") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("add_expense") },
                    icon = { Text("💸") },
                    label = { Text("Add") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("history") },
                    icon = { Text("📜") },
                    label = { Text("History") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("reports") },
                    icon = { Text("📊") },
                    label = { Text("Reports") }
                )
            }
        }
    ) { innerPadding ->
        // NavHost defines all the destinations in our app
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("dashboard") { DashboardScreen(viewModel) }
            composable("add_expense") { AddExpenseScreen(viewModel) }
            composable("history") { HistoryScreen(viewModel) }
            composable("reports") { ReportsScreen(viewModel) }
        }
    }
}
