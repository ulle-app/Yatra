package com.yatra.templetrip.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.TempleHindu
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.yatra.templetrip.ui.animation.fadeInScreen
import com.yatra.templetrip.ui.animation.fadeOutScreen
import com.yatra.templetrip.ui.animation.slideInFromRight
import com.yatra.templetrip.ui.animation.slideOutToLeft
import com.yatra.templetrip.ui.animation.slideInFromLeft
import com.yatra.templetrip.ui.animation.slideOutToRight
import com.yatra.templetrip.ui.screens.auth.LoginScreen
import com.yatra.templetrip.ui.screens.auth.RegisterScreen
import com.yatra.templetrip.ui.screens.festivals.FestivalsScreen
import com.yatra.templetrip.ui.screens.home.HomeScreen
import com.yatra.templetrip.ui.screens.plan.PlanScreen
import com.yatra.templetrip.ui.screens.profile.ProfileScreen
import com.yatra.templetrip.ui.screens.temple.TempleDetailScreen
import com.yatra.templetrip.ui.theme.BackgroundWhite
import com.yatra.templetrip.ui.theme.OrangePrimary
import com.yatra.templetrip.ui.theme.TextSecondary

/**
 * Bottom navigation item configuration
 */
data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

/**
 * Bottom navigation items
 */
val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, "Temples", Icons.Filled.TempleHindu, Icons.Outlined.TempleHindu),
    BottomNavItem(Screen.Plan, "Plan", Icons.Filled.Map, Icons.Outlined.Map),
    BottomNavItem(Screen.Festivals, "Festivals", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
    BottomNavItem(Screen.Profile, "Profile", Icons.Filled.Person, Icons.Outlined.Person)
)

/**
 * Main app navigation with bottom navigation bar and screen transitions.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // Screens that should show bottom nav
    val showBottomNav = currentDestination?.route in listOf(
        Screen.Home.route,
        Screen.Plan.route,
        Screen.Festivals.route,
        Screen.Profile.route,
        Screen.SavedPlans.route,
        Screen.Visits.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomNav) {
                NavigationBar(
                    containerColor = BackgroundWhite
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any {
                            it.route == item.screen.route
                        } == true

                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) },
                            selected = selected,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = OrangePrimary,
                                selectedTextColor = OrangePrimary,
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary,
                                indicatorColor = OrangePrimary.copy(alpha = 0.1f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding),
            // Default transitions
            enterTransition = { fadeInScreen() },
            exitTransition = { fadeOutScreen() },
            popEnterTransition = { fadeInScreen() },
            popExitTransition = { fadeOutScreen() }
        ) {
            // Main tabs (fade transitions)
            composable(
                route = Screen.Home.route,
                enterTransition = { fadeIn(tween(300)) },
                exitTransition = { fadeOut(tween(200)) }
            ) {
                HomeScreen(navController = navController)
            }

            composable(
                route = Screen.Plan.route,
                enterTransition = { fadeIn(tween(300)) },
                exitTransition = { fadeOut(tween(200)) }
            ) {
                PlanScreen(navController = navController)
            }

            composable(
                route = Screen.Festivals.route,
                enterTransition = { fadeIn(tween(300)) },
                exitTransition = { fadeOut(tween(200)) }
            ) {
                FestivalsScreen(navController = navController)
            }

            composable(
                route = Screen.Profile.route,
                enterTransition = { fadeIn(tween(300)) },
                exitTransition = { fadeOut(tween(200)) }
            ) {
                ProfileScreen(navController = navController)
            }

            // Auth screens (slide transitions)
            composable(
                route = Screen.Login.route,
                enterTransition = { slideInFromRight() },
                exitTransition = { slideOutToLeft() },
                popEnterTransition = { slideInFromLeft() },
                popExitTransition = { slideOutToRight() }
            ) {
                LoginScreen(navController = navController)
            }

            composable(
                route = Screen.Register.route,
                enterTransition = { slideInFromRight() },
                exitTransition = { slideOutToLeft() },
                popEnterTransition = { slideInFromLeft() },
                popExitTransition = { slideOutToRight() }
            ) {
                RegisterScreen(navController = navController)
            }

            // Detail screens (slide transitions)
            composable(
                route = Screen.TempleDetail.route,
                arguments = listOf(navArgument("templeId") { type = NavType.StringType }),
                enterTransition = { slideInFromRight() },
                exitTransition = { slideOutToLeft() },
                popEnterTransition = { slideInFromLeft() },
                popExitTransition = { slideOutToRight() }
            ) { backStackEntry ->
                val templeId = backStackEntry.arguments?.getString("templeId") ?: return@composable
                TempleDetailScreen(templeId = templeId, navController = navController)
            }
        }
    }
}
