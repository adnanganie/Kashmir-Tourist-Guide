package com.example.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.R

enum class KashmirDistrict(
    val displayName: String,
    val epithet: String
) {
    SRINAGAR("Srinagar", "Lakes & Mughal Gardens"),
    ANANTNAG("Anantnag", "Springs & Lidder Valley"),
    BARAMULLA("Baramulla", "Gulmarg & Ancient Capitals"),
    BUDGAM("Budgam", "High Meadows & Sufi Heritage"),
    SHOPIAN("Shopian", "Mughal Road & Apple Orchards"),
    KUPWARA("Kupwara", "Bangus & Lolab Valleys"),
    BANDIPORA("Bandipora", "Wular Lake & Gurez Highlands"),
    GANDERBAL("Ganderbal", "Sonamarg & Sacred Springs"),
    PULWAMA("Pulwama", "Saffron Fields & Stone Ruins"),
    KULGAM("Kulgam", "Aharbal Falls & Sufi Shrines")
}

enum class LandmarkCategory(@StringRes val labelRes: Int) {
    ALL(R.string.cat_all),
    LANDMARKS(R.string.cat_landmarks),
    MUGHAL_GARDENS(R.string.cat_gardens),
    SACRED_HERITAGE(R.string.cat_sacred),
    ALPINE_VALLEYS(R.string.cat_valleys),
    LIVING_CULTURE(R.string.cat_cultural)
}

data class KashmirSite(
    val id: String,
    val name: String,
    val kashmiriSubtitle: String,
    val region: String,
    val district: KashmirDistrict,
    val categories: List<LandmarkCategory>,
    val era: String,
    val elevation: String,
    val bestSeason: String,
    val visitingHours: String,
    val tagline: String,
    val story: String,
    val culturalSignificance: String,
    val highlights: List<String>,
    val visitorTips: List<String>,
    val latitude: Double,
    val longitude: Double,
    @DrawableRes val imageRes: Int,
    val featured: Boolean = false
)

data class CraftTradition(
    val id: String,
    val name: String,
    val localName: String,
    val originQuarter: String,
    val description: String,
    val artisanTip: String
)

data class CulinaryTradition(
    val id: String,
    val name: String,
    val localName: String,
    val keyIngredients: String,
    val description: String
)

data class KashmiriPhrase(
    val phrase: String,
    val pronunciation: String,
    val meaning: String,
    val usageNote: String
)

data class EtiquetteRule(
    val title: String,
    val guidance: String
)

data class KashmirSeason(
    val id: String,
    val name: String,
    val kashmiriName: String,
    val months: String,
    val temperatureRange: String,
    val moodSummary: String,
    val highlights: List<String>,
    val packingNote: String,
    val recommendedSiteIds: List<String>
)

data class HeritageTrail(
    val id: String,
    val title: String,
    val subtitle: String,
    val duration: String,
    val area: String,
    val summary: String,
    val stopIds: List<String>
)
