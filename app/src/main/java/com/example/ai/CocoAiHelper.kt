package com.example.ai

import com.example.model.Provider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object CocoAiHelper {
    suspend fun getResponse(prompt: String, district: String, providers: List<Provider>): String {
        return withContext(Dispatchers.IO) {
            val lower = prompt.lowercase()
            val districtProviders = providers.filter { it.district.equals(district, ignoreCase = true) }
            
            when {
                lower.contains("hi") || lower.contains("hello") || lower.contains("namaskaram") -> 
                    "Namaskaram! Welcome to MALLU Local. I am COCO, your AI assistant. Looking for an electrician, plumber, coconut tree climber, or bridal artist in $district? Just ask!"
                
                lower.contains("coconut") || lower.contains("climber") -> {
                    val climber = providers.find { it.categoryId == "kerala_special" }
                    if (climber != null) "We have verified traditional experts like ${climber.name} (${climber.phone}) in ${climber.district} ready for coconut harvesting and palm cleaning!"
                    else "You can find traditional coconut climbers in our Kerala Special category."
                }
                
                lower.contains("plumber") || lower.contains("electrician") || lower.contains("repair") -> {
                    if (districtProviders.isNotEmpty()) "Here are top-rated professionals in $district:\n" + districtProviders.joinToString("\n") { "• ${it.name} (${it.categoryName}) - ${it.priceText} (${it.phone})" }
                    else "We have skilled home maintenance experts across all districts in Kerala. Check the Home Maintenance tab!"
                }
                
                lower.contains("book") -> "To book a service, simply tap on any provider profile in the Explore or Home tab and select 'Book Service' with your preferred date and time!"
                
                else -> "Namaskaram! In $district, we have verified providers for home repairs, personal care, transport, cleaning, and Kerala special services. How can I assist your search today?"
            }
        }
    }
}
