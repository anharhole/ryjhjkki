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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.MalluAppViewModel
import com.example.ui.components.BookingItemCard
import com.example.ui.theme.*

@Composable
fun BookingsScreen(viewModel: MalluAppViewModel) {
    val bookings by viewModel.bookings.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightDeep)
            .padding(16.dp)
    ) {
        Text(
            text = "My Bookings & Timeline",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = Color.White
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Track your service requests from dispatch to completion",
            style = MaterialTheme.typography.bodySmall,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (bookings.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.EventNote, contentDescription = "No bookings", tint = SecondaryText, modifier = Modifier.size(56.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("No active bookings", style = MaterialTheme.typography.titleMedium, color = Color.White)
                    Text("Explore trusted local professionals in Orkatteri", style = MaterialTheme.typography.bodySmall, color = SecondaryText)
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(bookings) { booking ->
                    BookingItemCard(
                        booking = booking,
                        onStatusChange = { newStatus ->
                            viewModel.updateBookingStatus(booking.id, newStatus)
                        }
                    )
                }
            }
        }
    }
}
