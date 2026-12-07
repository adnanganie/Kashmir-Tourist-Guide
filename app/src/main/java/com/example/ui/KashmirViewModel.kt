package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.KashmirCatalog
import com.example.data.KashmirSite
import com.example.data.LandmarkCategory
import com.example.data.SavedPlacesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

data class KashmirUiState(
    val allSites: List<KashmirSite> = KashmirCatalog.sites,
    val featuredSites: List<KashmirSite> = KashmirCatalog.sites.filter { it.featured },
    val filteredSites: List<KashmirSite> = KashmirCatalog.sites,
    val savedSites: List<KashmirSite> = emptyList(),
    val savedSiteIds: Set<String> = emptySet(),
    val selectedCategory: LandmarkCategory = LandmarkCategory.ALL,
    val searchQuery: String = "",
    val selectedSeasonId: String = defaultSeasonId(),
    val selectedDetailSiteId: String? = null
)

private fun defaultSeasonId(): String {
    return when (Calendar.getInstance().get(Calendar.MONTH)) {
        Calendar.MARCH, Calendar.APRIL, Calendar.MAY -> "spring"
        Calendar.JUNE, Calendar.JULY, Calendar.AUGUST -> "summer"
        Calendar.SEPTEMBER, Calendar.OCTOBER, Calendar.NOVEMBER -> "autumn"
        else -> "winter"
    }
}

class KashmirViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = SavedPlacesRepository(application.applicationContext)

    private val selectedCategory = MutableStateFlow(LandmarkCategory.ALL)
    private val searchQuery = MutableStateFlow("")
    private val selectedSeasonId = MutableStateFlow(defaultSeasonId())
    private val selectedDetailSiteId = MutableStateFlow<String?>(null)

    val uiState: StateFlow<KashmirUiState> = combine(
        repository.savedSiteIds,
        selectedCategory,
        searchQuery,
        selectedSeasonId,
        selectedDetailSiteId
    ) { savedIds, category, query, seasonId, detailId ->
        val normalizedQuery = query.trim().lowercase()
        val filtered = KashmirCatalog.sites.filter { site ->
            val matchesCategory = category == LandmarkCategory.ALL || category in site.categories
            val matchesQuery = normalizedQuery.isEmpty() ||
                site.name.lowercase().contains(normalizedQuery) ||
                site.region.lowercase().contains(normalizedQuery) ||
                site.kashmiriSubtitle.lowercase().contains(normalizedQuery) ||
                site.tagline.lowercase().contains(normalizedQuery) ||
                site.era.lowercase().contains(normalizedQuery)
            matchesCategory && matchesQuery
        }
        val savedList = KashmirCatalog.sites.filter { it.id in savedIds }

        KashmirUiState(
            allSites = KashmirCatalog.sites,
            featuredSites = KashmirCatalog.sites.filter { it.featured },
            filteredSites = filtered,
            savedSites = savedList,
            savedSiteIds = savedIds,
            selectedCategory = category,
            searchQuery = query,
            selectedSeasonId = seasonId,
            selectedDetailSiteId = detailId
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = KashmirUiState()
    )

    fun onCategorySelected(category: LandmarkCategory) {
        selectedCategory.value = category
    }

    fun onSearchQueryChanged(query: String) {
        searchQuery.value = query
    }

    fun resetFilters() {
        selectedCategory.value = LandmarkCategory.ALL
        searchQuery.value = ""
    }

    fun onSeasonSelected(seasonId: String) {
        selectedSeasonId.value = seasonId
    }

    fun onSiteSelected(siteId: String?) {
        selectedDetailSiteId.value = siteId
    }

    fun toggleSaved(siteId: String) {
        viewModelScope.launch {
            repository.toggleSaved(siteId)
        }
    }
}
