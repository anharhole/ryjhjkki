package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.MalluAppViewModel
import com.example.model.Provider
import com.example.ui.components.ProviderCard
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedProvidersScreen(
    viewModel: MalluAppViewModel,
    onBackClick: () -> Unit,
    onProviderClick: (Provider) -> Unit
) {
    val providers by viewModel.providers.collectAsState()
    val savedIds by viewModel.savedProviderIds.collectAsState()

    val savedList = providers.filter { savedIds.contains(it.id) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Saved Providers") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = LightBackground)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LightBackground)
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            if (savedList.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.BookmarkBorder, contentDescription = "Empty", tint = SecondaryText, modifier = Modifier.size(56.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("No saved providers yet", style = MaterialTheme.typography.titleMedium, color = DarkText)
                        Text("Tap the bookmark icon on any provider profile", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(savedList) { provider ->
                        ProviderCard(
                            provider = provider,
                            isSaved = true,
                            onSaveClick = { viewModel.toggleSaveProvider(provider.id) },
                            onClick = { onProviderClick(provider) }
                        )
                    }
                }
            }
        }
    }
}
