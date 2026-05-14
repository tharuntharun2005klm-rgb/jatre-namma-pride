package com.example.jatrenammapride

import androidx.compose.runtime.Immutable
import java.time.LocalTime

@Immutable
data class JatraEvent(
    val id: String,
    val title: String,
    val description: String,
    val startTime: LocalTime,
    val endTime: LocalTime,
    val location: String,
    val status: EventStatus = EventStatus.UPCOMING
)

enum class EventStatus {
    COMPLETED, ONGOING, UPCOMING
}

@Immutable
data class CulturalStory(
    val id: String,
    val title: String,
    val content: String,
    val imageUrl: String? = null,
    val category: String
)

@Immutable
data class LostItem(
    val id: String,
    val title: String,
    val description: String,
    val contact: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isResolved: Boolean = false,
    val type: LostItemType = LostItemType.LOST
)

enum class LostItemType {
    LOST, FOUND
}

val mockLostItems = listOf(
    LostItem("l1", "Silver Anklet", "Lost a single silver anklet near the temple entrance. It has small bells.", "9876543210"),
    LostItem("l2", "Black Leather Wallet", "Contains Aadhaar card and some cash. Lost near the Ratha Beedi.", "9900112233"),
    LostItem("l3", "Found: Keys with Keychain", "Found a bunch of keys with a Ganesha keychain near the food stalls.", "9448877665", type = LostItemType.FOUND),
    LostItem("l4", "Blue Water Bottle", "Milton brand, blue color. Left behind at the cultural stage.", "9123456789")
)

val mockEvents = listOf(
    JatraEvent(
        "1", "Ganapathi Pooja", "Auspicious beginning of the Jatra with Ganesha rituals.",
        LocalTime.of(6, 0), LocalTime.of(7, 30), "Main Temple Entrance"
    ),
    JatraEvent(
        "2", "Rathotsava Preparation", "Decorating the sacred chariot (Ratha) with flowers and flags.",
        LocalTime.of(8, 0), LocalTime.of(10, 0), "Ratha Beedi (Chariot Street)"
    ),
    JatraEvent(
        "3", "Grand Chariot Procession", "The main event where thousands pull the sacred chariot.",
        LocalTime.of(10, 30), LocalTime.of(13, 30), "Town Square", EventStatus.ONGOING
    ),
    JatraEvent(
        "4", "Cultural Folk Dance", "Traditional Dollu Kunitha and Yakshagana performances.",
        LocalTime.of(15, 0), LocalTime.of(18, 0), "Open Air Theatre"
    ),
    JatraEvent(
        "5", "Deepotsava", "Festival of lights with thousands of oil lamps lit around the lake.",
        LocalTime.of(19, 0), LocalTime.of(21, 0), "Temple Lake (Pushkarni)"
    )
)

val mockStories = listOf(
    CulturalStory(
        "s1", "The Legend of the Ratha",
        "The chariot signifies the body, and the deity within is the soul. Pulling the Ratha symbolizes the journey of the soul towards enlightenment. Legend says the first Ratha was built 500 years ago by a local artisan inspired by a divine dream...",
        category = "Tradition"
    ),
    CulturalStory(
        "s2", "Dollu Kunitha: The Heartbeat of Jatra",
        "Dollu Kunitha is a major popular drum dance of Karnataka. Accompanied by singing, it provides spectacular variety and complexity of skills in the process of demonstration. It is performed to honor Lord Beereshwara...",
        category = "Folk Art"
    ),
    CulturalStory(
        "s3", "Sacred Prasad of our Village",
        "The Jatra is incomplete without the 'Sajjige' and 'Kusal' served as prasad. These recipes have been passed down for generations, using locally sourced jaggery and ghee from the village cows...",
        category = "Cuisine"
    )
)
