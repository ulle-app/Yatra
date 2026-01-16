package com.yatra.templetrip.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.yatra.templetrip.ui.components.FullWidthButton
import com.yatra.templetrip.ui.components.PrimaryButton
import com.yatra.templetrip.ui.components.SecondaryButton
import com.yatra.templetrip.ui.components.StatCard
import com.yatra.templetrip.ui.navigation.Screen
import com.yatra.templetrip.ui.theme.BackgroundGray
import com.yatra.templetrip.ui.theme.BackgroundWhite
import com.yatra.templetrip.ui.theme.BlueAccent
import com.yatra.templetrip.ui.theme.BlueSurface
import com.yatra.templetrip.ui.theme.CrowdLow
import com.yatra.templetrip.ui.theme.CrowdLowSurface
import com.yatra.templetrip.ui.theme.DefaultAppShapes
import com.yatra.templetrip.ui.theme.Dimens
import com.yatra.templetrip.ui.theme.Error
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.OrangeSurface
import com.yatra.templetrip.ui.theme.SurfaceWhite
import com.yatra.templetrip.ui.theme.TextPrimary
import com.yatra.templetrip.ui.theme.TextSecondary

/**
 * Profile screen showing user information and settings.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (uiState.isLoggedIn) {
                        IconButton(onClick = { /* TODO: Edit profile */ }) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Edit profile"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundWhite
                )
            )
        },
        containerColor = BackgroundGray
    ) { paddingValues ->
        if (uiState.isLoggedIn) {
            LoggedInProfile(
                uiState = uiState,
                navController = navController,
                onLogout = { viewModel.logout() },
                modifier = Modifier.padding(paddingValues)
            )
        } else {
            LoggedOutProfile(
                navController = navController,
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}

/**
 * Profile content when user is logged in.
 */
@Composable
private fun LoggedInProfile(
    uiState: ProfileUiState,
    navController: NavController,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // User info header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = BackgroundWhite
        ) {
            Column(
                modifier = Modifier.padding(Dimens.current.spacingXl),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Avatar
                Surface(
                    modifier = Modifier.size(80.dp),
                    shape = DefaultAppShapes.full,
                    color = OrangeSurface
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            modifier = Modifier.size(40.dp),
                            tint = OrangePrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(Dimens.current.spacingLg))

                Text(
                    text = uiState.user?.name ?: "Devotee",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Text(
                    text = uiState.user?.email ?: "user@example.com",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(Dimens.current.spacingLg))

        // Stats row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.current.screenPaddingHorizontal),
            horizontalArrangement = Arrangement.spacedBy(Dimens.current.spacingMd)
        ) {
            StatCard(
                value = uiState.savedPlansCount.toString(),
                label = "Plans",
                icon = Icons.Default.Map,
                modifier = Modifier.weight(1f),
                iconTint = OrangePrimary,
                iconBackgroundColor = OrangeSurface
            )

            StatCard(
                value = uiState.visitsCount.toString(),
                label = "Visits",
                icon = Icons.Default.Place,
                modifier = Modifier.weight(1f),
                iconTint = BlueAccent,
                iconBackgroundColor = BlueSurface
            )

            StatCard(
                value = uiState.favoritesCount.toString(),
                label = "Favorites",
                icon = Icons.Default.Favorite,
                modifier = Modifier.weight(1f),
                iconTint = CrowdLow,
                iconBackgroundColor = CrowdLowSurface
            )
        }

        Spacer(modifier = Modifier.height(Dimens.current.spacingXl))

        // Menu sections
        ProfileMenuSection(title = "Activity") {
            ProfileMenuItem(
                icon = Icons.Default.Map,
                title = "Saved Plans",
                subtitle = "${uiState.savedPlansCount} plans",
                onClick = { navController.navigate(Screen.SavedPlans.route) }
            )
            ProfileMenuItem(
                icon = Icons.Default.History,
                title = "Visit History",
                subtitle = "${uiState.visitsCount} temples visited",
                onClick = { navController.navigate(Screen.Visits.route) }
            )
            ProfileMenuItem(
                icon = Icons.Default.Favorite,
                title = "Favorites",
                subtitle = "${uiState.favoritesCount} temples saved",
                onClick = { /* TODO */ }
            )
        }

        Spacer(modifier = Modifier.height(Dimens.current.spacingLg))

        ProfileMenuSection(title = "Preferences") {
            ProfileMenuItem(
                icon = Icons.Default.Notifications,
                title = "Notifications",
                subtitle = "Manage alerts and updates",
                onClick = { /* TODO */ }
            )
            ProfileMenuItem(
                icon = Icons.Default.Event,
                title = "Festival Reminders",
                subtitle = "Get notified about upcoming festivals",
                onClick = { /* TODO */ }
            )
            ProfileMenuItem(
                icon = Icons.Default.Settings,
                title = "Settings",
                subtitle = "App preferences and account",
                onClick = { navController.navigate(Screen.Settings.route) }
            )
        }

        Spacer(modifier = Modifier.height(Dimens.current.spacingXl))

        // Logout button
        SecondaryButton(
            text = "Log Out",
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.current.screenPaddingHorizontal),
            icon = Icons.AutoMirrored.Filled.ExitToApp
        )

        Spacer(modifier = Modifier.height(Dimens.current.spacingXl))
    }
}

/**
 * Profile content when user is logged out.
 */
@Composable
private fun LoggedOutProfile(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimens.current.spacingXl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icon
        Surface(
            modifier = Modifier.size(100.dp),
            shape = DefaultAppShapes.full,
            color = OrangeSurface
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(50.dp),
                    tint = OrangePrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(Dimens.current.spacingXl))

        Text(
            text = "Sign in to access your profile",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(Dimens.current.spacingSm))

        Text(
            text = "Create and save pilgrimage plans, track your temple visits, and get personalized recommendations.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.padding(horizontal = Dimens.current.spacingXl)
        )

        Spacer(modifier = Modifier.height(Dimens.current.spacingXxl))

        FullWidthButton(
            text = "Sign In",
            onClick = { navController.navigate(Screen.Login.route) }
        )

        Spacer(modifier = Modifier.height(Dimens.current.spacingMd))

        SecondaryButton(
            text = "Create Account",
            onClick = { navController.navigate(Screen.Register.route) },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

/**
 * Menu section with title and items.
 */
@Composable
private fun ProfileMenuSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier.padding(horizontal = Dimens.current.screenPaddingHorizontal)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = TextSecondary,
            modifier = Modifier.padding(bottom = Dimens.current.spacingSm)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = DefaultAppShapes.card,
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
        ) {
            content()
        }
    }
}

/**
 * Individual menu item.
 */
@Composable
private fun ProfileMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = SurfaceWhite
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.current.spacingLg),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Dimens.current.spacingLg)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = OrangePrimary
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = TextSecondary
            )
        }
    }

    HorizontalDivider(
        modifier = Modifier.padding(start = 64.dp),
        color = BackgroundGray
    )
}
