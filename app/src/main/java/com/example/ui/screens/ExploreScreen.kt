package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
fun ExploreScreen(
    viewModel: MalluAppViewModel,
    onProviderClick: (Provider) -> Unit
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategoryId by viewModel.selectedCategoryId.collectAsState()
    val providers by viewModel.providers.collectAsState()
    val savedIds by viewModel.savedProviderIds.collectAsState()

    var districtFilter by remember { mutableStateOf("All Localities") }

    val filteredProviders = providers.filter { provider ->
        val matchesSearch = searchQuery.isBlank() ||
                provider.name.contains(searchQuery, ignoreCase = true) ||
                provider.categoryName.contains(searchQuery, ignoreCase = true) ||
                provider.description.contains(searchQuery, ignoreCase = true) ||
                provider.specialties.any { it.contains(searchQuery, ignoreCase = true) }

        val matchesCategory = selectedCategoryId == null || provider.categoryId == selectedCategoryId
        val matchesDistrict = districtFilter == "All Localities" || 
                provider.town.equals(districtFilter, ignoreCase = true) || 
                provider.district.equals(districtFilter, ignoreCase = true)

        matchesSearch && matchesCategory && matchesDistrict
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightDeep)
            .padding(16.dp)
    ) {
        Text(
            text = "Explore Directory",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = Color.White
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Search Field
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            placeholder = { Text("Search services, skills, or providers...", color = SecondaryText) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = ElectricLavender) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear", tint = SecondaryText)
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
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

        Spacer(modifier = Modifier.height(12.dp))

        // Category Filter Chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            item {
                FilterChip(
                    selected = selectedCategoryId == null,
                    onClick = { viewModel.selectCategory(null) },
                    label = { Text("All Categories") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MainPurple,
                        selectedLabelColor = Color.White,
                        containerColor = DarkPurpleSurface,
                        labelColor = SecondaryText
                    )
                )
            }
            items(MalluRepository.categories) { cat ->
                FilterChip(
                    selected = selectedCategoryId == cat.id,
                    onClick = { viewModel.selectCategory(cat.id) },
                    label = { Text(cat.name) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MainPurple,
                        selectedLabelColor = Color.White,
                        containerColor = DarkPurpleSurface,
                        labelColor = SecondaryText
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Locality filter row (Orkatteri focus)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            item {
                FilterChip(
                    selected = districtFilter == "All Localities",
                    onClick = { districtFilter = "All Localities" },
                    label = { Text("All Kozhikode") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VibrantViolet,
                        selectedLabelColor = Color.White,
                        containerColor = DarkPurpleSurface,
                        labelColor = SecondaryText
                    )
                )
            }
            items(MalluRepository.orkatteriLocalities) { loc ->
                FilterChip(
                    selected = districtFilter == loc,
                    onClick = { districtFilter = loc },
                    label = { Text(loc) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VibrantViolet,
                        selectedLabelColor = Color.White,
                        containerColor = DarkPurpleSurface,
                        labelColor = SecondaryText
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Showing ${filteredProviders.size} verified professionals",
            style = MaterialTheme.typography.bodySmall,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (filteredProviders.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.SearchOff, contentDescription = "No results", tint = SecondaryText, modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("No matching services found", style = MaterialTheme.typography.titleMedium, color = Color.White)
                    Text("Try clearing filters or search terms", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(filteredProviders) { provider ->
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
}
