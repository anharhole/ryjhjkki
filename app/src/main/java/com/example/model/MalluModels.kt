package com.example.model

data class ServiceCategory(
    val id: String,
    val name: String,
    val description: String,
    val iconName: String,
    val providerCount: Int
)

data class Provider(
    val id: String,
    val name: String,
    val categoryId: String,
    val categoryName: String,
    val district: String,
    val town: String,
    val rating: Double,
    val reviewsCount: Int,
    val experienceYears: Int,
    val phone: String,
    val description: String,
    val priceText: String,
    val verified: Boolean,
    val avatarInitials: String,
    val specialties: List<String>,
    // Service-specific metadata for tailored profile layouts
    val vehicleInfo: String? = null,
    val salonSpecialty: String? = null,
    val cateringCapacity: String? = null,
    val safetyCertified: Boolean = true
)

data class Booking(
    val id: String,
    val providerId: String,
    val providerName: String,
    val serviceName: String,
    val date: String,
    val time: String,
    val notes: String,
    val status: BookingStatus,
    val timestamp: Long = System.currentTimeMillis()
)

enum class BookingStatus {
    PENDING, ACCEPTED, COMPLETED, CANCELLED
}

data class ChatMessage(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis(),
    val hasError: Boolean = false
)
