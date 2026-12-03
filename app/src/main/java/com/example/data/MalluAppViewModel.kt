package com.example.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.CocoAiHelper
import com.example.model.Booking
import com.example.model.BookingStatus
import com.example.model.ChatMessage
import com.example.model.Provider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

class MalluAppViewModel(application: Application) : AndroidViewModel(application) {

    private val _selectedDistrict = MutableStateFlow("Kozhikode")
    val selectedDistrict: StateFlow<String> = _selectedDistrict.asStateFlow()

    private val _selectedTown = MutableStateFlow("Orkatteri")
    val selectedTown: StateFlow<String> = _selectedTown.asStateFlow()

    private val _isGpsLocation = MutableStateFlow(true)
    val isGpsLocation: StateFlow<Boolean> = _isGpsLocation.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategoryId = MutableStateFlow<String?>(null)
    val selectedCategoryId: StateFlow<String?> = _selectedCategoryId.asStateFlow()

    private val _providers = MutableStateFlow<List<Provider>>(MalluRepository.initialProviders)
    val providers: StateFlow<List<Provider>> = _providers.asStateFlow()

    private val _bookings = MutableStateFlow<List<Booking>>(
        listOf(
            Booking(
                id = "b1",
                providerId = "ork_1",
                providerName = "Ratheesh K.P.",
                serviceName = "House Wiring Check",
                date = "2026-12-05",
                time = "10:00 AM",
                notes = "Check main distribution board in Orkatteri home",
                status = BookingStatus.ACCEPTED
            )
        )
    )
    val bookings: StateFlow<List<Booking>> = _bookings.asStateFlow()

    private val _savedProviderIds = MutableStateFlow<Set<String>>(setOf("ork_1", "ork_2"))
    val savedProviderIds: StateFlow<Set<String>> = _savedProviderIds.asStateFlow()

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                id = "m1",
                text = "Namaskaram! I am COCO, your AI assistant for MALLU Local in Orkatteri, Kozhikode. How can I help you connect with verified local professionals today?",
                isUser = false
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    fun updateLocation(district: String, town: String, isGps: Boolean) {
        _selectedDistrict.value = district
        _selectedTown.value = town
        _isGpsLocation.value = isGps
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(catId: String?) {
        _selectedCategoryId.value = if (_selectedCategoryId.value == catId) null else catId
    }

    fun toggleSaveProvider(providerId: String) {
        _savedProviderIds.update { current ->
            if (current.contains(providerId)) current - providerId else current + providerId
        }
    }

    fun addProvider(provider: Provider) {
        _providers.update { listOf(provider) + it }
    }

    fun createBooking(providerId: String, providerName: String, serviceName: String, date: String, time: String, notes: String): Booking {
        val newBooking = Booking(
            id = "b_" + UUID.randomUUID().toString().substring(0, 6),
            providerId = providerId,
            providerName = providerName,
            serviceName = serviceName,
            date = date,
            time = time,
            notes = notes,
            status = BookingStatus.PENDING
        )
        _bookings.update { listOf(newBooking) + it }
        return newBooking
    }

    fun updateBookingStatus(bookingId: String, status: BookingStatus) {
        _bookings.update { list ->
            list.map { if (it.id == bookingId) it.copy(status = status) else it }
        }
    }

    fun sendUserMessage(text: String) {
        if (text.isBlank()) return
        val userMsg = ChatMessage(id = UUID.randomUUID().toString(), text = text, isUser = true)
        _chatMessages.update { it + userMsg }
        
        viewModelScope.launch {
            _isAiLoading.value = true
            val responseText = CocoAiHelper.getResponse(text, _selectedDistrict.value, _providers.value)
            val aiMsg = ChatMessage(id = UUID.randomUUID().toString(), text = responseText, isUser = false)
            _chatMessages.update { it + aiMsg }
            _isAiLoading.value = false
        }
    }
}
