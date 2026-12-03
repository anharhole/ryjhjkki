package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Provider
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProviderDetailScreen(
    provider: Provider,
    onBackClick: () -> Unit,
    onBookClick: (Provider) -> Unit
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Provider Profile") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = LightBackground)
            )
        },
        bottomBar = {
            Surface(
                color = SurfaceCardColor,
                tonalElevation = 8.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = {
                            val intent = Intent(Intent.ACTION_DIAL).apply {
                                data = Uri.parse("tel:${provider.phone.replace(" ", "")}")
                            }
                            try { context.startActivity(intent) } catch (_: Exception) {}
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("call_provider_btn"),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MainPurple),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = "Call")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Call Provider")
                    }

                    Button(
                        onClick = { onBookClick(provider) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("book_service_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = MainPurple),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Default.EventAvailable, contentDescription = "Book")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Book Service", color = Color.White)
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LightBackground)
                .verticalScroll(scrollState)
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Header card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceCardColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(MainPurple, VibrantViolet)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = provider.avatarInitials,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 28.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = provider.name,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = DarkText
                        )
                        if (provider.verified) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Default.Verified, contentDescription = "Verified", tint = SuccessGreen, modifier = Modifier.size(20.dp))
                        }
                    }

                    Text(
                        text = provider.categoryName,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MainPurple,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = SecondaryText, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${provider.town}, ${provider.district} District",
                            style = MaterialTheme.typography.bodySmall,
                            color = SecondaryText
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Star, contentDescription = "Rating", tint = GoldRatingColor, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(2.dp))
                                Text("${provider.rating}", fontWeight = FontWeight.Bold)
                            }
                            Text("${provider.reviewsCount} reviews", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("${provider.experienceYears} Years", fontWeight = FontWeight.Bold, color = DarkText)
                            Text("Experience", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(provider.priceText, fontWeight = FontWeight.Bold, color = MainPurple, fontSize = 13.sp)
                            Text("Standard Rate", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Service-specific Attribute Cards
            if (provider.vehicleInfo != null) {
                InfoHighlightCard(title = "Vehicle Details", value = provider.vehicleInfo, icon = Icons.Default.DirectionsCar)
                Spacer(modifier = Modifier.height(16.dp))
            }
            if (provider.salonSpecialty != null) {
                InfoHighlightCard(title = "Salon Speciality", value = provider.salonSpecialty, icon = Icons.Default.Face)
                Spacer(modifier = Modifier.height(16.dp))
            }
            if (provider.cateringCapacity != null) {
                InfoHighlightCard(title = "Catering Capacity", value = provider.cateringCapacity, icon = Icons.Default.Restaurant)
                Spacer(modifier = Modifier.height(16.dp))
            }
            if (provider.categoryId == "kerala_special") {
                InfoHighlightCard(title = "Safety & Gear", value = "Fully safety harnessed, certified & insured traditional climber", icon = Icons.Default.Eco)
                Spacer(modifier = Modifier.height(16.dp))
            }

            // About Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceCardColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("About Provider", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = DarkText)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(provider.description, style = MaterialTheme.typography.bodyMedium, color = DarkText)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Specialties
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceCardColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Specialized Services", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = DarkText)
                    Spacer(modifier = Modifier.height(10.dp))
                    provider.specialties.forEach { spec ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Check", tint = MainPurple, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = spec, style = MaterialTheme.typography.bodyMedium, color = DarkText)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoHighlightCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SoftLavender)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = title, tint = MainPurple, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(title, style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                Text(value, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = DarkText)
            }
        }
    }
}
