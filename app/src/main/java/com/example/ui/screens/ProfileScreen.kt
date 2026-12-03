package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.MalluAppViewModel
import com.example.ui.theme.*

@Composable
fun ProfileScreen(
    viewModel: MalluAppViewModel,
    onNavigateSaved: () -> Unit,
    onNavigateBecomeProvider: () -> Unit,
    onNavigateSettings: () -> Unit
) {
    val selectedDistrict by viewModel.selectedDistrict.collectAsState()
    val selectedTown by viewModel.selectedTown.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBackground)
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .size(88.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(MainPurple, VibrantViolet)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "ML",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineMedium
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Kerala Resident",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = DarkText
        )
        Text(
            text = "$selectedTown, $selectedDistrict",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Options Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceCardColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                ProfileMenuItem(
                    icon = Icons.Default.Bookmark,
                    title = "Saved Providers",
                    subtitle = "View your favorite local experts",
                    onClick = onNavigateSaved
                )
                Divider(color = SoftLavender)
                ProfileMenuItem(
                    icon = Icons.Default.Work,
                    title = "Become a Service Provider",
                    subtitle = "List your professional service on MALLU Local",
                    onClick = onNavigateBecomeProvider
                )
                Divider(color = SoftLavender)
                ProfileMenuItem(
                    icon = Icons.Default.Settings,
                    title = "App Settings",
                    subtitle = "District preferences, notifications & help",
                    onClick = onNavigateSettings
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceCardColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("About MALLU Local", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = DarkText)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "MALLU Local is Kerala's dedicated marketplace connecting households with verified local plumbers, electricians, beauticians, cab drivers, and traditional experts like coconut tree climbers.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SecondaryText
                )
            }
        }
    }
}

@Composable
fun ProfileMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(MainPurple.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = title, tint = MainPurple, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = DarkText)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = SecondaryText)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = "Go", tint = SecondaryText)
    }
}
