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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.ImeAction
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

private val trendingServicesList = listOf(
    TrendingServiceItem(
        title = "Makeup Artist",
        subtitle = "Bridal & Party",
        imageUrl = "https://images.unsplash.com/photo-1487412720507-e7ab37603c6f?auto=format&fit=crop&w=700&q=85",
        categoryId = "beauty"
    ),
    TrendingServiceItem(
        title = "Taxi Service",
        subtitle = "Cabs & Airport",
        imageUrl = "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?auto=format&fit=crop&w=700&q=85",
        categoryId = "transport"
    ),
    TrendingServiceItem(
        title = "Plumbing",
        subtitle = "Leaks & Fitting",
        imageUrl = "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?auto=format&fit=crop&w=700&q=85",
        categoryId = "home_maint"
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

    val filteredProviders = providers.filter { provider ->
        val matchesLocation = provider.district.equals(selectedDistrict, ignoreCase = true)
        val matchesSearch = searchQuery.isBlank() ||
            provider.name.contains(searchQuery, ignoreCase = true) ||
            provider.categoryName.contains(searchQuery, ignoreCase = true) ||
            provider.description.contains(searchQuery, ignoreCase = true) ||
            provider.specialties.any { it.contains(searchQuery, ignoreCase = true) }
        matchesLocation && matchesSearch
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightDeep)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp)
    ) {
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(Color(0xFF7900FF), Color(0xFF4A00A8)))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Home, contentDescription = "KERA LOCAL", tint = Color.White, modifier = Modifier.size(22.dp))
                }
                Spacer(Modifier.width(11.dp))
                Column {
                    Text("KERA LOCAL", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = 0.7.sp), color = Color.White)
                    Row(
                        modifier = Modifier.clickable { showLocalityDialog = true },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = ElectricLavender, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(2.dp))
                        Text("$selectedTown, $selectedDistrict", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                        Icon(Icons.Default.ExpandMore, contentDescription = "Change location", tint = SecondaryText, modifier = Modifier.size(16.dp))
                    }
                }
            }
            IconButton(
                onClick = { },
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(DarkPurpleSurface)
            ) {
                Icon(Icons.Default.NotificationsNone, contentDescription = "Notifications", tint = ElectricLavender)
            }
        }

        Spacer(Modifier.height(17.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(23.dp),
            colors = CardDefaults.cardColors(containerColor = DarkPurpleSurface),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Box(modifier = Modifier.fillMaxWidth().height(192.dp)) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=85",
                    contentDescription = "Kerala tropical landscape and backwaters",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier.fillMaxSize().background(
                        Brush.verticalGradient(
                            0.0f to Color(0x22050009),
                            0.35f to Color(0x44050009),
                            1.0f to Color(0xF2050009)
                        )
                    )
                )
                Column(modifier = Modifier.align(Alignment.BottomStart).padding(18.dp)) {
                    Text(
                        "Discover Local Services",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Spacer(Modifier.height(4.dp))
                    Text("Smarter. Faster. Closer.", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = ElectricLavender)
                }
            }
        }

        Spacer(Modifier.height(15.dp))
        OutlinedTextField(
            value = searchQuery,
            onValueChange = viewModel::updateSearchQuery,
            placeholder = { Text("Search anything...", color = SecondaryText) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = ElectricLavender) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear search", tint = SecondaryText)
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().testTag("home_search_bar"),
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MainPurple,
                unfocusedBorderColor = CardPurpleSurface,
                focusedContainerColor = DarkPurpleSurface,
                unfocusedContainerColor = DarkPurpleSurface,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = ElectricLavender
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { onNavigateExplore() }),
            singleLine = true
        )

        Spacer(Modifier.height(17.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            QuickActionButton(Icons.Default.Apps, "Services", onNavigateExplore)
            QuickActionButton(Icons.Default.People, "Providers", onNavigateExplore)
            QuickActionButton(Icons.Default.EventNote, "Bookings", onNavigateBookings)
            QuickActionButton(Icons.Default.MoreHoriz, "More", onNavigateExplore)
        }

        Spacer(Modifier.height(19.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Trending Services in Orkatteri", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Color.White)
            TextButton(onClick = onNavigateExplore, contentPadding = PaddingValues(horizontal = 5.dp)) {
                Text("See all", color = ElectricLavender, fontWeight = FontWeight.Bold)
            }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            items(trendingServicesList) { item ->
                TrendingServiceCard(item = item) {
                    viewModel.selectCategory(item.categoryId)
                    onNavigateExplore()
                }
            }
        }

        Spacer(Modifier.height(19.dp))
        Card(
            modifier = Modifier.fillMaxWidth().clickable(onClick = onNavigateCoco).testTag("coco_ai_banner"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = DarkPurpleSurface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Row(
                modifier = Modifier.background(Brush.horizontalGradient(listOf(Color(0xFF1E0737), Color(0xFF16052B))))
                    .padding(horizontal = 17.dp, vertical = 17.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(48.dp).clip(CircleShape)
                        .background(Brush.radialGradient(listOf(Color(0x887900FF), Color(0x227900FF)))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = "COCO AI", tint = ElectricLavender, modifier = Modifier.size(25.dp))
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("COCO AI", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Color.White)
                    Text("Ask anything...", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                }
                Icon(Icons.Default.ChevronRight, contentDescription = "Open COCO AI", tint = ElectricLavender)
            }
        }

        Spacer(Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth().clickable(onClick = onNavigateEmergency).testTag("emergency_shortcut"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = ErrorRed.copy(alpha = 0.14f))
        ) {
            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.PhoneInTalk, contentDescription = "Emergency", tint = ErrorRed, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Emergency Assistance", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                    Text("Call 112 for immediate local emergency help", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                }
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = SecondaryText)
            }
        }

        Spacer(Modifier.height(19.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Verified Local Professionals", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Color.White)
            TextButton(onClick = onNavigateExplore, contentPadding = PaddingValues(horizontal = 5.dp)) {
                Text("See More", color = ElectricLavender, fontWeight = FontWeight.Bold)
            }
        }
        filteredProviders.take(4).forEach { provider ->
            ProviderCard(
                provider = provider,
                isSaved = savedIds.contains(provider.id),
                onSaveClick = { viewModel.toggleSaveProvider(provider.id) },
                onClick = { onProviderClick(provider) }
            )
        }
        Spacer(Modifier.height(28.dp))
    }

    if (showLocalityDialog) {
        AlertDialog(
            onDismissRequest = { showLocalityDialog = false },
            title = { Text("Select Orkatteri & Surroundings", color = Color.White) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    MalluRepository.orkatteriLocalities.forEach { locality ->
                        TextButton(
                            onClick = {
                                viewModel.updateLocation("Kozhikode", locality, true)
                                showLocalityDialog = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(locality, color = SoftLavender, fontSize = 16.sp) }
                    }
                }
            },
            containerColor = DarkPurpleSurface,
            confirmButton = { TextButton(onClick = { showLocalityDialog = false }) { Text("Close", color = ElectricLavender) } }
        )
    }
}

@Composable
fun TrendingServiceCard(item: TrendingServiceItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier.width(150.dp).height(166.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = DarkPurpleSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color.Transparent, Color(0xCC050509), Color(0xF216052B)))
                )
            )
            Column(modifier = Modifier.align(Alignment.BottomStart).padding(11.dp)) {
                Text(item.title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = Color.White, maxLines = 1)
                Text(item.subtitle, style = MaterialTheme.typography.labelMedium, color = ElectricLavender, maxLines = 1)
            }
        }
    }
}

@Composable
fun QuickActionButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable(onClick = onClick)) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = DarkPurpleSurface,
            tonalElevation = 2.dp,
            modifier = Modifier.size(62.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = label, tint = ElectricLavender, modifier = Modifier.size(26.dp))
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium), color = Color.White)
    }
}
