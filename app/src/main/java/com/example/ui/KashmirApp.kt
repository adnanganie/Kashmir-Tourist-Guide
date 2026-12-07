package com.example.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.KashmirCatalog
import com.example.ui.screens.CultureScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SiteDetailScreen
import com.example.ui.screens.TrailsAndSeasonsScreen

const val ROUTE_EXPLORE = "explore"
const val ROUTE_CULTURE = "culture"
const val ROUTE_TRAILS = "trails"
const val ROUTE_SAVED = "saved"
const val ROUTE_DETAIL_PATTERN = "detail/{siteId}"

private fun detailRoute(siteId: String) = "detail/$siteId"

private enum class TopDestination(
    val route: String,
    @StringRes val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    EXPLORE(ROUTE_EXPLORE, R.string.nav_explore, Icons.Filled.Explore, Icons.Outlined.Explore),
    CULTURE(ROUTE_CULTURE, R.string.nav_culture, Icons.Filled.Palette, Icons.Outlined.Palette),
    TRAILS(ROUTE_TRAILS, R.string.nav_trails, Icons.Filled.Map, Icons.Outlined.Map),
    SAVED(ROUTE_SAVED, R.string.nav_saved, Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder)
}

@Composable
fun KashmirApp(
    viewModel: KashmirViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_EXPLORE

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp
        val isExpandedListDetail = maxWidth >= 840.dp
        val isOnDetailScreen = currentRoute.startsWith("detail/")

        fun openSite(siteId: String) {
            viewModel.onSiteSelected(siteId)
            if (!isExpandedListDetail) {
                navController.navigate(detailRoute(siteId)) {
                    launchSingleTop = true
                }
            }
        }

        val mainContent: @Composable (Modifier) -> Unit = { contentModifier ->
            NavHost(
                navController = navController,
                startDestination = ROUTE_EXPLORE,
                modifier = contentModifier
            ) {
                composable(ROUTE_EXPLORE) {
                    ExploreScreen(
                        uiState = uiState,
                        onSearchQueryChanged = viewModel::onSearchQueryChanged,
                        onDistrictSelected = viewModel::onDistrictSelected,
                        onCategorySelected = viewModel::onCategorySelected,
                        onResetFilters = viewModel::resetFilters,
                        onSiteClick = ::openSite,
                        onToggleSave = viewModel::toggleSaved,
                        onOpenSeasonsClick = { navigateTopLevel(ROUTE_TRAILS) }
                    )
                }
                composable(ROUTE_CULTURE) {
                    CultureScreen()
                }
                composable(ROUTE_TRAILS) {
                    TrailsAndSeasonsScreen(
                        selectedSeasonId = uiState.selectedSeasonId,
                        onSeasonSelected = viewModel::onSeasonSelected,
                        onSiteClick = ::openSite
                    )
                }
                composable(ROUTE_SAVED) {
                    SavedScreen(
                        savedSites = uiState.savedSites,
                        selectedDetailSiteId = uiState.selectedDetailSiteId,
                        onSiteClick = ::openSite,
                        onToggleSave = viewModel::toggleSaved,
                        onExploreClick = { navigateTopLevel(ROUTE_EXPLORE) }
                    )
                }
                composable(
                    route = ROUTE_DETAIL_PATTERN,
                    arguments = listOf(navArgument("siteId") { type = NavType.StringType })
                ) { entry ->
                    val siteId = entry.arguments?.getString("siteId")
                    val site = siteId?.let { KashmirCatalog.siteById(it) } ?: KashmirCatalog.sites.first()
                    SiteDetailScreen(
                        site = site,
                        isSaved = site.id in uiState.savedSiteIds,
                        showBackButton = true,
                        onBackClick = { navController.popBackStack() },
                        onToggleSave = { viewModel.toggleSaved(site.id) }
                    )
                }
            }
        }

        if (useNavigationRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.statusBarsPadding()
                ) {
                    TopDestination.entries.forEach { dest ->
                        val selected = currentRoute == dest.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTopLevel(dest.route) },
                            icon = {
                                NavDestinationIcon(
                                    destination = dest,
                                    selected = selected,
                                    savedCount = uiState.savedSites.size
                                )
                            },
                            label = { Text(text = stringResource(dest.labelRes)) },
                            modifier = Modifier.testTag("nav_rail_${dest.route}")
                        )
                    }
                }

                if (isExpandedListDetail) {
                    Box(modifier = Modifier.weight(0.52f).fillMaxHeight()) {
                        mainContent(Modifier.fillMaxSize())
                    }
                    VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Box(modifier = Modifier.weight(0.48f).fillMaxHeight()) {
                        val activeSite = uiState.selectedDetailSiteId
                            ?.let { KashmirCatalog.siteById(it) }
                            ?: uiState.filteredSites.firstOrNull()
                            ?: KashmirCatalog.sites.firstOrNull()
                        if (activeSite != null) {
                            SiteDetailScreen(
                                site = activeSite,
                                isSaved = activeSite.id in uiState.savedSiteIds,
                                showBackButton = false,
                                onBackClick = {},
                                onToggleSave = { viewModel.toggleSaved(activeSite.id) }
                            )
                        } else {
                            EmptyDetailPane()
                        }
                    }
                } else {
                    mainContent(Modifier.weight(1f).fillMaxHeight())
                }
            }
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                bottomBar = {
                    if (!isOnDetailScreen) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                        ) {
                            TopDestination.entries.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = {
                                        NavDestinationIcon(
                                            destination = dest,
                                            selected = selected,
                                            savedCount = uiState.savedSites.size
                                        )
                                    },
                                    label = { Text(text = stringResource(dest.labelRes)) },
                                    modifier = Modifier.testTag("nav_bar_${dest.route}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                mainContent(
                    Modifier
                        .fillMaxSize()
                        .padding(bottom = innerPadding.calculateBottomPadding())
                )
            }
        }
    }
}

@Composable
private fun NavDestinationIcon(
    destination: TopDestination,
    selected: Boolean,
    savedCount: Int
) {
    val icon = if (selected) destination.selectedIcon else destination.unselectedIcon
    if (destination == TopDestination.SAVED && savedCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                ) {
                    Text(text = savedCount.toString())
                }
            }
        ) {
            Icon(
                imageVector = icon,
                contentDescription = stringResource(destination.labelRes)
            )
        }
    } else {
        Icon(
            imageVector = icon,
            contentDescription = stringResource(destination.labelRes)
        )
    }
}

@Composable
private fun EmptyDetailPane() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.Explore,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(44.dp)
        )
        Text(
            text = stringResource(R.string.select_place_prompt),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}
