package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.MalluAppViewModel
import com.example.model.Provider
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingWizardScreen(
    provider: Provider,
    viewModel: MalluAppViewModel,
    onBackClick: () -> Unit,
    onBookingSuccess: () -> Unit
) {
    var serviceName by remember { mutableStateOf(provider.categoryName) }
    var date by remember { mutableStateOf("2026-12-05") }
    var time by remember { mutableStateOf("10:00 AM") }
    var notes by remember { mutableStateOf("") }
    var confirmed by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Book Service") },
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
                .verticalScroll(scrollState)
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            if (confirmed) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceCardColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = "Success", tint = SuccessGreen, modifier = Modifier.size(56.dp))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Booking Confirmed!", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = DarkText)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Your request has been successfully sent to ${provider.name}.", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = onBookingSuccess,
                            colors = ButtonDefaults.buttonColors(containerColor = MainPurple),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("View My Bookings", color = Color.White)
                        }
                    }
                }
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceCardColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Booking with ${provider.name}", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = DarkText)
                        Text(provider.priceText, style = MaterialTheme.typography.bodySmall, color = MainPurple)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = serviceName,
                    onValueChange = { serviceName = it },
                    label = { Text("Service Description / Task") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MainPurple,
                        unfocusedBorderColor = SoftLavender,
                        focusedContainerColor = SurfaceCardColor,
                        unfocusedContainerColor = SurfaceCardColor
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = date,
                    onValueChange = { date = it },
                    label = { Text("Date (YYYY-MM-DD)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MainPurple,
                        unfocusedBorderColor = SoftLavender,
                        focusedContainerColor = SurfaceCardColor,
                        unfocusedContainerColor = SurfaceCardColor
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = time,
                    onValueChange = { time = it },
                    label = { Text("Time (e.g. 10:00 AM)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MainPurple,
                        unfocusedBorderColor = SoftLavender,
                        focusedContainerColor = SurfaceCardColor,
                        unfocusedContainerColor = SurfaceCardColor
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Special Instructions or Address Details") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MainPurple,
                        unfocusedBorderColor = SoftLavender,
                        focusedContainerColor = SurfaceCardColor,
                        unfocusedContainerColor = SurfaceCardColor
                    ),
                    maxLines = 3
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        viewModel.createBooking(
                            providerId = provider.id,
                            providerName = provider.name,
                            serviceName = serviceName,
                            date = date,
                            time = time,
                            notes = notes
                        )
                        confirmed = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("confirm_booking_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = MainPurple),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Confirm Booking Request", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
