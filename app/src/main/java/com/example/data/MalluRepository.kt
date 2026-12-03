package com.example.data

import com.example.model.Provider
import com.example.model.ServiceCategory

object MalluRepository {
    // Eight core service categories; existing provider category IDs are retained so provider
    // profiles and category filtering continue to work with the current data.
    val categories = listOf(
        ServiceCategory("appliance_repair", "Appliance Repair", "AC, fridge, washing machine & electronics", "Build", 0),
        ServiceCategory("daily_needs", "Daily Needs", "Tiffin delivery, groceries & everyday help", "ShoppingBasket", 0),
        ServiceCategory("home_maint", "Home Services", "Plumbing, electrical, coconut climbing & well cleaning", "HomeRepairService", 42),
        ServiceCategory("beauty", "Beauty & Grooming", "Bridal makeup, styling & grooming", "Face", 28),
        ServiceCategory("construction", "Construction", "Masonry, painting & renovation", "Construction", 0),
        ServiceCategory("food_events", "Event Services", "Traditional Sadhya, tiffin & event crew", "Restaurant", 24),
        ServiceCategory("transport", "Rental Vehicles", "Local cabs, autos & vehicle rental", "DirectionsCar", 35),
        ServiceCategory("education", "Education & Tuition", "Local tutors, coaching & learning support", "School", 0)
    )

    val initialProviders = listOf(
        Provider(
            id = "ork_1",
            name = "Ratheesh K.P.",
            categoryId = "home_maint",
            categoryName = "Home Maintenance",
            district = "Kozhikode",
            town = "Orkatteri",
            rating = 4.9,
            reviewsCount = 48,
            experienceYears = 10,
            phone = "+91 98471 12345",
            description = "Expert residential electrician and wiring contractor based in Orkatteri. Fast response for power failures and home appliance repairs.",
            priceText = "₹350 / visit onwards",
            verified = true,
            avatarInitials = "RK",
            specialties = listOf("House Wiring", "Inverter Installation", "Fan & Light Fitting", "MCB Troubleshooting")
        ),
        Provider(
            id = "ork_2",
            name = "Sreejith V.",
            categoryId = "transport",
            categoryName = "Taxi & Transport",
            district = "Kozhikode",
            town = "Orkatteri",
            rating = 4.8,
            reviewsCount = 62,
            experienceYears = 8,
            phone = "+91 94472 98765",
            description = "Reliable local taxi & cab service covering Orkatteri, Vatakara railway station drops, and Kozhikode airport transfers.",
            priceText = "₹16 / km",
            verified = true,
            avatarInitials = "SV",
            specialties = listOf("Vatakara Station Drop", "Airport Cab", "Local Sightseeing", "24/7 Availability"),
            vehicleInfo = "Maruti Suzuki Dzire (AC)"
        ),
        Provider(
            id = "ork_3",
            name = "Divya Pradeep",
            categoryId = "beauty",
            categoryName = "Beauty & Salon",
            district = "Kozhikode",
            town = "Edacheri",
            rating = 5.0,
            reviewsCount = 39,
            experienceYears = 6,
            phone = "+91 98953 44556",
            description = "Professional bridal makeup artist and home beautician serving Orkatteri, Edacheri, and Nadapuram areas.",
            priceText = "₹1,000 onwards",
            verified = true,
            avatarInitials = "DP",
            specialties = listOf("Bridal Makeup", "Party Styling", "Facials & Threading", "Mehndi Art"),
            salonSpecialty = "Traditional Kerala & Modern Airbrush Makeup"
        ),
        Provider(
            id = "ork_4",
            name = "Chandran Master",
            categoryId = "kerala_special",
            categoryName = "Kerala Special",
            district = "Kozhikode",
            town = "Orkatteri",
            rating = 4.9,
            reviewsCount = 88,
            experienceYears = 20,
            phone = "+91 94951 33221",
            description = "Traditional professional coconut tree climbing, harvesting, and crown cleaning expert with safety gear across Orkatteri and surrounding panchayats.",
            priceText = "₹150 / tree",
            verified = true,
            avatarInitials = "CM",
            specialties = listOf("Coconut Harvesting", "Palm Cleaning", "Nut Plucking", "Safe Tree Pruning")
        ),
        Provider(
            id = "ork_5",
            name = "Shoukath Ali",
            categoryId = "home_maint",
            categoryName = "Home Maintenance",
            district = "Kozhikode",
            town = "Vatakara",
            rating = 4.7,
            reviewsCount = 51,
            experienceYears = 12,
            phone = "+91 97473 11999",
            description = "Master plumber specializing in bathroom pipe leak repairs, water tank plumbing, and pressure pump installations.",
            priceText = "₹300 / hour",
            verified = true,
            avatarInitials = "SA",
            specialties = listOf("Leak Repair", "PVC Fitting", "Motor Installation", "Bathroom Reno")
        ),
        Provider(
            id = "ork_6",
            name = "Anandan P.",
            categoryId = "food_events",
            categoryName = "Catering & Events",
            district = "Kozhikode",
            town = "Nadapuram",
            rating = 4.8,
            reviewsCount = 74,
            experienceYears = 15,
            phone = "+91 98475 88776",
            description = "Authentic Kerala traditional Sadhya catering and event management for weddings and family celebrations across Orkatteri and Nadapuram.",
            priceText = "Quote based",
            verified = true,
            avatarInitials = "AP",
            specialties = listOf("Traditional Sadhya", "Wedding Catering", "Event Serving", "Live Counters"),
            cateringCapacity = "Up to 500 Guests"
        )
    )

    val keralaDistricts = listOf(
        "Kozhikode", "Ernakulam", "Thiruvananthapuram", "Thrissur",
        "Kollam", "Alappuzha", "Kottayam", "Palakkad",
        "Malappuram", "Kannur", "Wayanad", "Idukki", "Pathanamthitta", "Kasaragod"
    )

    val orkatteriLocalities = listOf("Orkatteri", "Edacheri", "Vatakara", "Onchiyam", "Nadapuram", "Chombala")
}
