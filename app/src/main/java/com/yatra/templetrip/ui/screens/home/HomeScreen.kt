package com.yatra.templetrip.ui.screens.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.yatra.templetrip.ui.components.*
import com.yatra.templetrip.ui.navigation.Screen
import com.yatra.templetrip.ui.theme.*
import com.yatra.templetrip.ui.screens.chatbot.ChatbotFab
import com.yatra.templetrip.ui.screens.chatbot.ChatWindow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var searchExpanded by remember { mutableStateOf(false) }
    var showChat by remember { mutableStateOf(false) }

    if (showChat) {
        ChatWindow(onDismiss = { showChat = false })
    }

    Scaffold(
        topBar = {
            HomeTopBar(
                onSearchClick = { searchExpanded = !searchExpanded },
                isSearchExpanded = searchExpanded
            )
        },
        floatingActionButton = {
            ChatbotFab(onClick = { showChat = true }, expanded = false)
        },
        containerColor = BackgroundGray
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            AnimatedVisibility(
                visible = searchExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                SearchBar(
                    query = uiState.searchQuery,
                    onQueryChange = { viewModel.setSearchQuery(it) },
                    onSearch = { },
                    modifier = Modifier.fillMaxWidth().padding(Dimens.current.screenPaddingHorizontal),
                    placeholder = "Search temples, locations..."
                )
            }

            PullToRefreshBox(
                isRefreshing = uiState.isLoading,
                onRefresh = { viewModel.refresh() },
                modifier = Modifier.fillMaxSize()
            ) {
                when {
                    uiState.isLoading && uiState.filteredTemples.isEmpty() -> {
                        TempleGridShimmer(count = 4, modifier = Modifier.padding(Dimens.current.screenPaddingHorizontal))
                    }
                    uiState.filteredTemples.isEmpty() -> {
                        EmptyState(
                            type = EmptyStateType.NO_DATA,
                            title = if (uiState.searchQuery.isEmpty()) "Connecting to Yatra..." else "No results",
                            message = if (uiState.searchQuery.isEmpty()) "The server might be warming up. Please wait a moment." else "Try adjusting your search.",
                            actionLabel = "Retry Connection",
                            onAction = { viewModel.refresh() }
                        )
                    }
                    else -> {
                        LazyVerticalGrid(
                            columns = GridCells.Adaptive(minSize = 340.dp),
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(items = uiState.filteredTemples, key = { it.id }) { temple ->
                                TempleCard(
                                    temple = temple,
                                    onClick = { navController.navigate(Screen.TempleDetail.createRoute(temple.id)) },
                                    onAddToPlan = { }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeTopBar(onSearchClick: () -> Unit, isSearchExpanded: Boolean) {
    Surface(modifier = Modifier.fillMaxWidth(), color = BackgroundWhite, shadowElevation = 1.dp) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Default.TempleHindu, contentDescription = null, tint = OrangePrimary, modifier = Modifier.size(28.dp))
                Text("Yatra", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = TextPrimary)
                
                Surface(shape = MaterialTheme.shapes.small, color = CrowdLowSurface.copy(alpha = 0.5f)) {
                    Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(6.dp).background(CrowdLow, CircleShape))
                        Spacer(Modifier.width(4.dp))
                        Text("LIVE", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = CrowdLow)
                    }
                }
            }
            Row {
                IconButton(onClick = onSearchClick) {
                    Icon(Icons.Default.Search, contentDescription = "Search", tint = if (isSearchExpanded) OrangePrimary else TextSecondary)
                }
                IconButton(onClick = { }) {
                    Icon(Icons.Outlined.Notifications, contentDescription = "Notifications", tint = TextSecondary)
                }
            }
        }
    }
}
