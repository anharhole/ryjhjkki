package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.data.MalluAppViewModel
import com.example.data.MalluRepository
import com.example.ui.components.SplashLoadingScreen
import com.example.ui.screens.*
import com.example.ui.theme.LightBackground
import com.example.ui.theme.MainPurple
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var isLoading by remember { mutableStateOf(true) }

                if (isLoading) {
                    SplashLoadingScreen {
                        isLoading = false
                    }
                } else {
                    MalluMainApp()
                }
            }
        }
    }
}

@Composable
fun MalluMainApp() {
    val viewModel: MalluAppViewModel = viewModel()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "home"

    val showBottomBar = currentRoute in listOf("home", "explore", "bookings", "nearby", "profile")

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = LightBackground,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = LightBackground,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text("Home") },
                        selected = currentRoute == "home",
                        onClick = { navController.navigate("home") { popUpTo("home") { saveState = true } ; launchSingleTop = true; restoreState = true } },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = MainPurple, indicatorColor = MainPurple.copy(alpha = 0.15f))
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Explore, contentDescription = "Explore") },
                        label = { Text("Explore") },
                        selected = currentRoute == "explore",
                        onClick = { navController.navigate("explore") { popUpTo("home") { saveState = true } ; launchSingleTop = true; restoreState = true } },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = MainPurple, indicatorColor = MainPurple.copy(alpha = 0.15f))
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.EventNote, contentDescription = "Bookings") },
                        label = { Text("Bookings") },
                        selected = currentRoute == "bookings",
                        onClick = { navController.navigate("bookings") { popUpTo("home") { saveState = true } ; launchSingleTop = true; restoreState = true } },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = MainPurple, indicatorColor = MainPurple.copy(alpha = 0.15f))
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.NearMe, contentDescription = "Nearby") },
                        label = { Text("Nearby") },
                        selected = currentRoute == "nearby",
                        onClick = { navController.navigate("nearby") { popUpTo("home") { saveState = true } ; launchSingleTop = true; restoreState = true } },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = MainPurple, indicatorColor = MainPurple.copy(alpha = 0.15f))
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                        label = { Text("Profile") },
                        selected = currentRoute == "profile",
                        onClick = { navController.navigate("profile") { popUpTo("home") { saveState = true } ; launchSingleTop = true; restoreState = true } },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = MainPurple, indicatorColor = MainPurple.copy(alpha = 0.15f))
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(
                    viewModel = viewModel,
                    onNavigateExplore = { navController.navigate("explore") },
                    onNavigateBookings = { navController.navigate("bookings") },
                    onNavigateCoco = { navController.navigate("coco") },
                    onNavigateEmergency = { navController.navigate("emergency") },
                    onNavigateBecomeProvider = { navController.navigate("become_provider") },
                    onProviderClick = { provider -> navController.navigate("provider_detail/${provider.id}") }
                )
            }
            composable("explore") {
                ExploreScreen(
                    viewModel = viewModel,
                    onProviderClick = { provider -> navController.navigate("provider_detail/${provider.id}") }
                )
            }
            composable("bookings") {
                BookingsScreen(viewModel = viewModel)
            }
            composable("nearby") {
                NearbyScreen(
                    viewModel = viewModel,
                    onProviderClick = { provider -> navController.navigate("provider_detail/${provider.id}") }
                )
            }
            composable("profile") {
                ProfileScreen(
                    viewModel = viewModel,
                    onNavigateSaved = { navController.navigate("saved") },
                    onNavigateBecomeProvider = { navController.navigate("become_provider") },
                    onNavigateSettings = { navController.navigate("settings") }
                )
            }
            composable("coco") {
                CocoAiScreen(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable("emergency") {
                EmergencyScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable("become_provider") {
                BecomeProviderScreen(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable("saved") {
                SavedProvidersScreen(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() },
                    onProviderClick = { provider -> navController.navigate("provider_detail/${provider.id}") }
                )
            }
            composable("settings") {
                SettingsScreen(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(
                route = "provider_detail/{providerId}",
                arguments = listOf(navArgument("providerId") { type = NavType.StringType })
            ) { backStackEntry ->
                val providerId = backStackEntry.arguments?.getString("providerId")
                val allProviders by viewModel.providers.collectAsState()
                val provider = allProviders.find { it.id == providerId } ?: MalluRepository.initialProviders.first()
                ProviderDetailScreen(
                    provider = provider,
                    onBackClick = { navController.popBackStack() },
                    onBookClick = { p -> navController.navigate("booking_wizard/${p.id}") }
                )
            }
            composable(
                route = "booking_wizard/{providerId}",
                arguments = listOf(navArgument("providerId") { type = NavType.StringType })
            ) { backStackEntry ->
                val providerId = backStackEntry.arguments?.getString("providerId")
                val allProviders by viewModel.providers.collectAsState()
                val provider = allProviders.find { it.id == providerId } ?: MalluRepository.initialProviders.first()
                BookingWizardScreen(
                    provider = provider,
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() },
                    onBookingSuccess = {
                        navController.navigate("bookings") {
                            popUpTo("home")
                        }
                    }
                )
            }
        }
    }
}
