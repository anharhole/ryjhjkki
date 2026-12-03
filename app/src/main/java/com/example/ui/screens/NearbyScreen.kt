package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.MalluAppViewModel
import com.example.data.MalluRepository
import com.example.model.Provider
import com.example.ui.components.ProviderCard
import com.example.ui.theme.*

@Composable
fun NearbyScreen(
    viewModel: MalluAppViewModel,
    onProviderClick: (Provider) -> Unit
) {
    val selectedDistrict by viewModel.selectedDistrict.collectAsState()
    val selectedTown by viewModel.selectedTown.collectAsState()
    val isGps by viewModel.isGpsLocation.collectAsState()
    val providers by viewModel.providers.collectAsState()
    val savedIds by viewModel.savedProviderIds.collectAsState()

    val nearbyList = providers.filter { 
        it.district.equals(selectedDistrict, ignoreCase = true) ||
        MalluRepository.orkatteriLocalities.contains(it.town)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightDeep)
            .padding(16.dp)
    ) {
        Text(
            text = "Orkatteri & Nearby Radar",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = Color.White
        )
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = DarkPurpleSurface),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (isGps) Icons.Default.GpsFixed else Icons.Default.LocationOn,
                    contentDescription = "GPS",
                    tint = VibrantViolet
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Active Center: $selectedTown, Kozhikode",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Text(
                        text = "Covering Orkatteri, Edacheri, Vatakara & Nadapuram (10km radius)",
                        style = MaterialTheme.typography.bodySmall,
                        color = SecondaryText
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "${nearbyList.size} verified professionals active in your radar",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
            color = ElectricLavender
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(nearbyList) { provider ->
                ProviderCard(
                    provider = provider,
                    isSaved = savedIds.contains(provider.id),
                    onSaveClick = { viewModel.toggleSaveProvider(provider.id) },
                    onClick = { onProviderClick(provider) }
                )
            }
        }
    }
}
