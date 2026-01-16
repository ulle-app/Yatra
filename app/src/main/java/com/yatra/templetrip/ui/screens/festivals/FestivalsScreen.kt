package com.yatra.templetrip.ui.screens.festivals

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.yatra.templetrip.ui.components.EmptyState
import com.yatra.templetrip.ui.components.EmptyStateType
import com.yatra.templetrip.ui.components.ErrorState
import com.yatra.templetrip.ui.components.ErrorStateType
import com.yatra.templetrip.ui.components.FestivalCard
import com.yatra.templetrip.ui.components.ListItemShimmer
import com.yatra.templetrip.ui.theme.BackgroundGray
import com.yatra.templetrip.ui.theme.BackgroundWhite
import com.yatra.templetrip.ui.theme.Dimens
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.OrangeSurface
import com.yatra.templetrip.ui.theme.TextPrimary
import com.yatra.templetrip.ui.theme.TextSecondary
import com.yatra.templetrip.ui.theme.White

/**
 * Festivals screen showing upcoming festivals and their crowd impact.
 * Redesigned with:
 * - Info banner with gradient background
 * - Pull-to-refresh
 * - New FestivalCard component
 * - Improved loading and empty states
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FestivalsScreen(
    navController: NavController,
    viewModel: FestivalsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Festival Calendar", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundWhite,
                    titleContentColor = TextPrimary
                )
            )
        },
        containerColor = BackgroundGray
    ) { paddingValues ->
        PullToRefreshBox(
            isRefreshing = uiState.isLoading,
            onRefresh = { viewModel.refresh() },
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                uiState.isLoading && uiState.festivals.isEmpty() -> {
                    // Loading shimmer
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(Dimens.current.screenPaddingHorizontal),
                        verticalArrangement = Arrangement.spacedBy(Dimens.current.spacingMd)
                    ) {
                        items(5) {
                            ListItemShimmer(imageSize = 56.dp, lines = 2)
                        }
                    }
                }

                uiState.error != null -> {
                    ErrorState(
                        type = ErrorStateType.GENERIC,
                        message = uiState.error,
                        onRetry = { viewModel.refresh() }
                    )
                }

                uiState.festivals.isEmpty() -> {
                    EmptyState(
                        type = EmptyStateType.NO_DATA,
                        icon = Icons.Default.CalendarMonth,
                        title = "No festivals found",
                        message = "Check back later for upcoming festival information"
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(Dimens.current.screenPaddingHorizontal),
                        verticalArrangement = Arrangement.spacedBy(Dimens.current.spacingMd)
                    ) {
                        // Info banner
                        item {
                            FestivalInfoBanner()
                        }

                        // Festival list
                        items(
                            items = uiState.festivals,
                            key = { it.id }
                        ) { festival ->
                            FestivalCard(
                                festival = festival,
                                onClick = { /* TODO: Festival detail */ }
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Info banner explaining festival crowd impact.
 */
@Composable
private fun FestivalInfoBanner() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = OrangeSurface
    ) {
        Row(
            modifier = Modifier.padding(Dimens.current.spacingLg),
            horizontalArrangement = Arrangement.spacedBy(Dimens.current.spacingMd),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                tint = OrangePrimary
            )
            Column {
                Text(
                    text = "Festival Crowd Impact",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Text(
                    text = "Festivals can significantly increase crowd levels at temples. Plan your visits accordingly to avoid peak times.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
    }
}
