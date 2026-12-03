package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.MalluAppViewModel
import com.example.data.MalluRepository
import com.example.model.Provider
import com.example.ui.components.ProviderCard
import com.example.ui.theme.*

data class TrendingServiceItem(
    val title: String,
    val subtitle: String,
    val imageUrl: String,
    val categoryId: String
)

val trendingServicesList = listOf(
    TrendingServiceItem(
        title = "Makeup Artist",
        subtitle = "Bridal & Party",
        imageUrl = "https://images.unsplash.com/photo-1487412720507-e7ab37603c6f?auto=format&fit=crop&w=500&q=80",
        categoryId = "beauty"
    ),
    TrendingServiceItem(
        title = "Taxi Service",
        subtitle = "Cabs & Airport",
        imageUrl = "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?auto=format&fit=crop&w=500&q=80",
        categoryId = "transport"
    ),
    TrendingServiceItem(
        title = "Plumbing",
        subtitle = "Leaks & Fitting",
        imageUrl = "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?auto=format&fit=crop&w=500&q=80",
        categoryId = "home_maint"
    ),
    TrendingServiceItem(
        title = "Catering",
        subtitle = "Traditional Sadhya",
        imageUrl = "https://images.unsplash.com/photo-1555244162-803834f70033?auto=format&fit=crop&w=500&q=80",
        categoryId = "food_events"
    )
)

@Composable
fun HomeScreen(
    viewModel: MalluAppViewModel,
    onNavigateExplore: () -> Unit,
    onNavigateBookings: () -> Unit,
    onNavigateCoco: () -> Unit,
    onNavigateEmergency: () -> Unit,
    onNavigateBecomeProvider: () -> Unit,
    onProviderClick: (Provider) -> Unit
) {
    val selectedDistrict by viewModel.selectedDistrict.collectAsState()
    val selectedTown by viewModel.selectedTown.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val providers by viewModel.providers.collectAsState()
    val savedIds by viewModel.savedProviderIds.collectAsState()

    var showLocalityDialog by remember { mutableStateOf(false) }

    val filteredProviders = providers.filter { 
        it.district.equals(selectedDistrict, ignoreCase = true) || 
        it.name.contains(searchQuery, ignoreCase = true) ||
        it.categoryName.contains(searchQuery, ignoreCase = true)
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightDeep)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // TOP HEADER: Logo, Location, Notification Icon
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(MainPurple, VibrantViolet)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Home, contentDescription = "Logo", tint = Color.White, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "MALLU Local",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Row(
                        modifier = Modifier.clickable { showLocalityDialog = true },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = VibrantViolet, modifier = Modifier.size(13.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "$selectedTown, $selectedDistrict",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = SecondaryText
                        )
                        Icon(Icons.Default.ArrowDropDown, contentDescription = "Change", tint = SecondaryText, modifier = Modifier.size(15.dp))
                    }
                }
            }

            IconButton(
                onClick = {},
                modifier = Modifier
                    .clip(CircleShape)
                    .background(DarkPurpleSurface)
            ) {
                Icon(Icons.Default.NotificationsNone, contentDescription = "Notifications", tint = ElectricLavender)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // HERO SECTION WITH KERALA BACKWATER PHOTOGRAPHY
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = DarkPurpleSurface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
            ) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1000&q=80",
                    contentDescription = "Kerala Backwaters",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // Dark purple gradient overlay
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    MidnightDeep.copy(alpha = 0.85f),
                                    MidnightDeep
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(18.dp)
                ) {
                    Text(
                        text = "Discover Local Services",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Smarter. Faster. Closer.",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = AccentPink
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // SEARCH BAR
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            placeholder = { Text("Search anything...", color = SecondaryText) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = ElectricLavender) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear", tint = SecondaryText)
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("home_search_bar"),
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = VibrantViolet,
                unfocusedBorderColor = CardPurpleSurface,
                focusedContainerColor = DarkPurpleSurface,
                unfocusedContainerColor = DarkPurpleSurface,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // QUICK ACTIONS: Services, Providers, Bookings, More
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            QuickActionButton(icon = Icons.Default.Apps, label = "Services", onClick = onNavigateExplore)
            QuickActionButton(icon = Icons.Default.People, label = "Providers", onClick = onNavigateExplore)
            QuickActionButton(icon = Icons.Default.EventNote, label = "Bookings", onClick = onNavigateBookings)
            QuickActionButton(icon = Icons.Default.MoreHoriz, label = "More", onClick = onNavigateExplore)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // TRENDING SERVICES (Horizontal Photographic Cards)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Trending Services in Orkatteri",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
            TextButton(onClick = onNavigateExplore) {
                Text("See all", color = ElectricLavender, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(trendingServicesList) { item ->
                TrendingServiceCard(item = item) {
                    viewModel.selectCategory(item.categoryId)
                    onNavigateExplore()
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // COCO AI ASSISTANT CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onNavigateCoco)
                .testTag("coco_ai_banner"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = DarkPurpleSurface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(MainPurple.copy(alpha = 0.25f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = "COCO AI", tint = ElectricLavender, modifier = Modifier.size(24.dp))
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("COCO AI", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                    Text("Ask anything...", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                }
                Icon(Icons.Default.ChevronRight, contentDescription = "Open", tint = ElectricLavender)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // RED EMERGENCY ASSISTANCE STRIP
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onNavigateEmergency)
                .testTag("emergency_shortcut"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = ErrorRed.copy(alpha = 0.2f))
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.PhoneInTalk, contentDescription = "Emergency", tint = ErrorRed, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Emergency Assistance", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ErrorRed)
                    Text("Call 112 for immediate local emergency help", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // VERIFIED LOCAL PROFESSIONALS
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Verified Local Professionals",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
            TextButton(onClick = onNavigateExplore) {
                Text("See More", color = ElectricLavender, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        filteredProviders.take(4).forEach { provider ->
            ProviderCard(
                provider = provider,
                isSaved = savedIds.contains(provider.id),
                onSaveClick = { viewModel.toggleSaveProvider(provider.id) },
                onClick = { onProviderClick(provider) }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }

    if (showLocalityDialog) {
        AlertDialog(
            onDismissRequest = { showLocalityDialog = false },
            title = { Text("Select Orkatteri & Surroundings", color = Color.White) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    MalluRepository.orkatteriLocalities.forEach { loc ->
                        TextButton(
                            onClick = {
                                viewModel.updateLocation("Kozhikode", loc, true)
                                showLocalityDialog = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(loc, color = SoftLavender, fontSize = 16.sp)
                        }
                    }
                }
            },
            containerColor = DarkPurpleSurface,
            confirmButton = {
                TextButton(onClick = { showLocalityDialog = false }) {
                    Text("Close", color = ElectricLavender)
                }
            }
        )
    }
}

@Composable
fun TrendingServiceCard(item: TrendingServiceItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(130.dp)
            .height(155.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = DarkPurpleSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, DarkPurpleSurface)
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp)
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White,
                    maxLines = 1
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = SecondaryText,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun QuickActionButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = DarkPurpleSurface,
            tonalElevation = 2.dp,
            modifier = Modifier.size(64.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = label, tint = ElectricLavender, modifier = Modifier.size(26.dp))
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium), color = Color.White)
    }
}
