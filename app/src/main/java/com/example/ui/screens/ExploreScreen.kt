package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.FilterVintage
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.LocationCity
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Terrain
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.KashmirCatalog
import com.example.data.KashmirDistrict
import com.example.data.LandmarkCategory
import com.example.ui.KashmirUiState
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.FeaturedLandmarkCard
import com.example.ui.components.KhatambandDivider
import com.example.ui.components.LandmarkListCard

@Composable
fun ExploreScreen(
    uiState: KashmirUiState,
    onSearchQueryChanged: (String) -> Unit,
    onDistrictSelected: (KashmirDistrict?) -> Unit,
    onCategorySelected: (LandmarkCategory) -> Unit,
    onResetFilters: () -> Unit,
    onSiteClick: (String) -> Unit,
    onToggleSave: (String) -> Unit,
    onOpenSeasonsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeSeason = KashmirCatalog.seasons.firstOrNull { it.id == uiState.selectedSeasonId }
        ?: KashmirCatalog.seasons.first()
    val showFeaturedCarousel = uiState.selectedDistrict == null &&
        uiState.selectedCategory == LandmarkCategory.ALL &&
        uiState.searchQuery.isBlank()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("explore_list"),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Editorial Full-Bleed Hero Banner
        item(key = "hero_banner") {
            KashmirHeroBanner(
                seasonBadge = "${activeSeason.kashmiriName} • ${activeSeason.name} Guide",
                onSeasonClick = onOpenSeasonsClick
            )
        }

        // Search Field
        item(key = "search_field") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchQueryChanged,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_landmarks_placeholder),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { onSearchQueryChanged("") },
                                modifier = Modifier.testTag("clear_search_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = stringResource(R.string.clear_search_cd)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 640.dp)
                        .testTag("search_landmarks_input")
                )
            }
        }

        // All 10 Districts Horizontal Browser
        item(key = "districts_header") {
            EditorialSectionHeader(
                kicker = stringResource(R.string.districts_section_kicker),
                title = stringResource(R.string.districts_section_title),
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        item(key = "districts_carousel") {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item(key = "district_all") {
                    DistrictSelectorCard(
                        title = stringResource(R.string.all_districts_label),
                        subtitle = "Complete Valley Guide",
                        placeCount = uiState.allSites.size,
                        selected = uiState.selectedDistrict == null,
                        onClick = { onDistrictSelected(null) },
                        modifier = Modifier.testTag("district_card_all")
                    )
                }
                items(KashmirDistrict.entries, key = { it.name }) { district ->
                    DistrictSelectorCard(
                        title = district.displayName,
                        subtitle = district.epithet,
                        placeCount = KashmirCatalog.countByDistrict(district),
                        selected = uiState.selectedDistrict == district,
                        onClick = { onDistrictSelected(district) },
                        modifier = Modifier.testTag("district_card_${district.name.lowercase()}")
                    )
                }
            }
        }

        // Category Filter Row
        item(key = "category_chips") {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(LandmarkCategory.entries, key = { it.name }) { category ->
                    val selected = uiState.selectedCategory == category
                    FilterChip(
                        selected = selected,
                        onClick = { onCategorySelected(category) },
                        label = {
                            Text(
                                text = stringResource(id = category.labelRes),
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = categoryIcon(category),
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier.testTag("category_chip_${category.name.lowercase()}")
                    )
                }
            }
        }

        // Featured Landmarks Carousel
        if (showFeaturedCarousel) {
            item(key = "featured_header") {
                EditorialSectionHeader(
                    kicker = stringResource(R.string.featured_heritage_subtitle),
                    title = stringResource(R.string.featured_heritage_title),
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            item(key = "featured_carousel") {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(uiState.featuredSites, key = { "featured_${it.id}" }) { site ->
                        FeaturedLandmarkCard(
                            site = site,
                            isSaved = site.id in uiState.savedSiteIds,
                            onClick = { onSiteClick(site.id) },
                            onToggleSave = { onToggleSave(site.id) }
                        )
                    }
                }
            }

            item(key = "divider_after_featured") {
                KhatambandDivider(modifier = Modifier.padding(horizontal = 24.dp))
            }
        }

        // All / Filtered Sites Section Header
        item(key = "all_sites_header") {
            val districtLabel = uiState.selectedDistrict?.displayName
            val categoryLabel = if (uiState.selectedCategory == LandmarkCategory.ALL) {
                null
            } else {
                stringResource(uiState.selectedCategory.labelRes)
            }
            val sectionTitle = when {
                districtLabel != null && categoryLabel != null -> "$districtLabel • $categoryLabel"
                districtLabel != null -> "$districtLabel District"
                categoryLabel != null -> categoryLabel
                else -> stringResource(R.string.all_sites_title)
            }
            val kickerText = if (uiState.selectedDistrict != null) {
                "${uiState.selectedDistrict.epithet} • ${uiState.filteredSites.size} places"
            } else {
                "${uiState.filteredSites.size} curated places across 10 districts"
            }
            EditorialSectionHeader(
                kicker = kickerText,
                title = sectionTitle,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        if (uiState.filteredSites.isEmpty()) {
            item(key = "empty_filter_state") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Explore,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text = stringResource(R.string.no_matching_sites_title),
                            style = MaterialTheme.typography.titleLarge,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = stringResource(R.string.no_matching_sites_body),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Button(
                            onClick = onResetFilters,
                            modifier = Modifier.testTag("reset_filters_button")
                        ) {
                            Text(text = stringResource(R.string.reset_filters_action))
                        }
                    }
                }
            }
        } else {
            items(uiState.filteredSites, key = { it.id }) { site ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    LandmarkListCard(
                        site = site,
                        isSaved = site.id in uiState.savedSiteIds,
                        isSelected = uiState.selectedDetailSiteId == site.id,
                        onClick = { onSiteClick(site.id) },
                        onToggleSave = { onToggleSave(site.id) },
                        modifier = Modifier.widthIn(max = 640.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DistrictSelectorCard(
    title: String,
    subtitle: String,
    placeCount: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = if (selected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surfaceContainerLowest
    }
    val titleColor = if (selected) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    val subtitleColor = if (selected) {
        MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    val badgeBg = if (selected) {
        MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)
    } else {
        MaterialTheme.colorScheme.secondaryContainer
    }
    val badgeText = if (selected) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSecondaryContainer
    }

    Surface(
        modifier = modifier
            .width(168.dp)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        color = containerColor,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
        ),
        tonalElevation = if (selected) 3.dp else 0.dp
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.LocationCity,
                    contentDescription = null,
                    tint = if (selected) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = badgeBg
                ) {
                    Text(
                        text = "$placeCount",
                        style = MaterialTheme.typography.labelSmall,
                        color = badgeText,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = titleColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = subtitleColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun KashmirHeroBanner(
    seasonBadge: String,
    onSeasonClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(312.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_dal_lake_1796609660630),
            contentDescription = stringResource(R.string.hero_title),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Black.copy(alpha = 0.44f),
                            0.42f to Color.Black.copy(alpha = 0.22f),
                            0.78f to Color.Black.copy(alpha = 0.72f),
                            1.0f to Color.Black.copy(alpha = 0.88f)
                        )
                    )
                )
        )

        // Seasonal spotlight pill respecting top status bar notch
        Surface(
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp)
                .clickable(onClick = onSeasonClick)
                .testTag("hero_season_pill"),
            shape = RoundedCornerShape(50),
            color = Color.Black.copy(alpha = 0.45f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiaryContainer,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = seasonBadge,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White
                )
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 22.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = stringResource(R.string.hero_kicker),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.tertiaryContainer
            )
            Text(
                text = stringResource(R.string.hero_title),
                style = MaterialTheme.typography.displayLarge,
                color = Color.White
            )
            Text(
                text = stringResource(R.string.hero_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.widthIn(max = 520.dp)
            )
        }
    }
}

private fun categoryIcon(category: LandmarkCategory): ImageVector = when (category) {
    LandmarkCategory.ALL -> Icons.Rounded.Explore
    LandmarkCategory.LANDMARKS -> Icons.Rounded.AccountBalance
    LandmarkCategory.MUGHAL_GARDENS -> Icons.Rounded.LocalFlorist
    LandmarkCategory.SACRED_HERITAGE -> Icons.Rounded.FilterVintage
    LandmarkCategory.ALPINE_VALLEYS -> Icons.Rounded.Terrain
    LandmarkCategory.LIVING_CULTURE -> Icons.Rounded.Palette
}
