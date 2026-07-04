package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.AppViewModel
import com.example.ui.AppViewModelFactory
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.*

class MainActivity : ComponentActivity() {
    private val viewModel: AppViewModel by viewModels {
        AppViewModelFactory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                
                NavHost(
                    navController = navController,
                    startDestination = "login",
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable("login") {
                        AuthScreen(viewModel = viewModel, navController = navController)
                    }
                    composable("home") {
                        AppLayout(viewModel = viewModel, navController = navController, currentRoute = "home") { innerPadding ->
                            HomeScreen(viewModel = viewModel, navController = navController)
                        }
                    }
                    composable("materials") {
                        AppLayout(viewModel = viewModel, navController = navController, currentRoute = "materials") { innerPadding ->
                            MaterialsScreen(viewModel = viewModel, navController = navController)
                        }
                    }
                    composable("material_detail/{id}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
                        MaterialDetailScreen(productId = id, viewModel = viewModel, navController = navController)
                    }
                    composable("vehicles") {
                        AppLayout(viewModel = viewModel, navController = navController, currentRoute = "vehicles") { innerPadding ->
                            VehiclesScreen(viewModel = viewModel, navController = navController)
                        }
                    }
                    composable("booking/{id}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
                        BookingScreen(vehicleId = id, viewModel = viewModel, navController = navController)
                    }
                    composable("cart") {
                        AppLayout(viewModel = viewModel, navController = navController, currentRoute = "cart") { innerPadding ->
                            CartScreen(viewModel = viewModel, navController = navController)
                        }
                    }
                    composable("profile") {
                        AppLayout(viewModel = viewModel, navController = navController, currentRoute = "profile") { innerPadding ->
                            ProfileScreen(viewModel = viewModel, navController = navController)
                        }
                    }
                    composable("order_tracking/{id}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
                        OrderTrackingScreen(orderId = id, viewModel = viewModel, navController = navController)
                    }
                    composable("admin") {
                        AdminScreen(viewModel = viewModel, navController = navController)
                    }
                    composable("chat") {
                        SupportChatScreen(viewModel = viewModel, navController = navController)
                    }
                }
            }
        }
    }
}
