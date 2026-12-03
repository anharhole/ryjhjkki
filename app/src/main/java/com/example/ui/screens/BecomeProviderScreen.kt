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
import com.example.data.MalluRepository
import com.example.model.Provider
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BecomeProviderScreen(
    viewModel: MalluAppViewModel,
    onBackClick: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var selectedCatId by remember { mutableStateOf("home_maint") }
    var district by remember { mutableStateOf("Ernakulam") }
    var town by remember { mutableStateOf("Kochi") }
    var phone by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("₹500 onwards") }
    var experienceYears by remember { mutableStateOf("5") }
    var success by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Become a Service Provider") },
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
            if (success) {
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
                        Text("Registration Successful!", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = DarkText)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Your profile has been listed on MALLU Local.", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = onBackClick,
                            colors = ButtonDefaults.buttonColors(containerColor = MainPurple),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Return to Explore", color = Color.White)
                        }
                    }
                }
            } else {
                Text(
                    text = "List Your Professional Service",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = DarkText
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name") },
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
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone Number") },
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
                    value = district,
                    onValueChange = { district = it },
                    label = { Text("Kerala District (e.g. Kozhikode)") },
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
                    value = town,
                    onValueChange = { town = it },
                    label = { Text("Town / Locality (e.g. Mavoor Road)") },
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
                    value = priceText,
                    onValueChange = { priceText = it },
                    label = { Text("Pricing / Rate (e.g. ₹400 / visit)") },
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
                    value = experienceYears,
                    onValueChange = { experienceYears = it },
                    label = { Text("Experience (Years)") },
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
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Service Description & Expertise") },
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
                        if (name.isNotBlank() && phone.isNotBlank()) {
                            val initials = name.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("")
                            val newProv = Provider(
                                id = "prov_" + System.currentTimeMillis(),
                                name = name,
                                categoryId = selectedCatId,
                                categoryName = MalluRepository.categories.find { it.id == selectedCatId }?.name ?: "General Service",
                                district = district,
                                town = town,
                                rating = 5.0,
                                reviewsCount = 1,
                                experienceYears = experienceYears.toIntOrNull() ?: 3,
                                phone = phone,
                                description = description.ifBlank { "Professional local service provider." },
                                priceText = priceText,
                                verified = false,
                                avatarInitials = initials.ifBlank { "MP" },
                                specialties = listOf("General Support", "Quality Assurance")
                            )
                            viewModel.addProvider(newProv)
                            success = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("register_provider_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = MainPurple),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Register Service Provider", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
