package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Timeline
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.ExecutivePreferencesRepository
import com.example.ui.ExecutiveViewModel
import com.example.ui.components.ExecutiveProfileDialog
import com.example.ui.components.ExecutiveTopBar
import com.example.ui.components.TestimonialDetailDialog
import com.example.ui.screens.CareerScreen
import com.example.ui.screens.ConnectScreen
import com.example.ui.screens.ExpertiseScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.TestimonialsScreen
import com.example.ui.theme.ExecutivePortfolioTheme
import kotlinx.coroutines.launch

enum class ExecutiveDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    Home(
        route = "home",
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_home"
    ),
    Career(
        route = "career",
        labelRes = R.string.nav_career,
        selectedIcon = Icons.Rounded.Timeline,
        unselectedIcon = Icons.Outlined.Timeline,
        testTag = "nav_career"
    ),
    Expertise(
        route = "expertise",
        labelRes = R.string.nav_expertise,
        selectedIcon = Icons.Rounded.WorkspacePremium,
        unselectedIcon = Icons.Outlined.WorkspacePremium,
        testTag = "nav_expertise"
    ),
    Testimonials(
        route = "testimonials",
        labelRes = R.string.nav_testimonials,
        selectedIcon = Icons.Rounded.FormatQuote,
        unselectedIcon = Icons.Outlined.FormatQuote,
        testTag = "nav_testimonials"
    ),
    Connect(
        route = "connect",
        labelRes = R.string.nav_connect,
        selectedIcon = Icons.Rounded.Mail,
        unselectedIcon = Icons.Outlined.MailOutline,
        testTag = "nav_connect"
    )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val preferencesRepository = ExecutivePreferencesRepository(applicationContext)

        setContent {
            val viewModel: ExecutiveViewModel = viewModel(
                factory = ExecutiveViewModel.Factory(preferencesRepository)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            SideEffect {
                val style = if (uiState.isDarkTheme) {
                    SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
                } else {
                    SystemBarStyle.light(
                        android.graphics.Color.TRANSPARENT,
                        android.graphics.Color.TRANSPARENT
                    )
                }
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
            }

            ExecutivePortfolioTheme(darkTheme = uiState.isDarkTheme) {
                ExecutiveAppScaffold(viewModel = viewModel)
            }
        }
    }
}

@Composable
private fun ExecutiveAppScaffold(
    viewModel: ExecutiveViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ExecutiveDestination.Home.route
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    fun navigateTo(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        val useNavRail = maxWidth >= 840.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.surface,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                )
            },
            topBar = {
                ExecutiveTopBar(
                    isDarkTheme = uiState.isDarkTheme,
                    onToggleTheme = viewModel::toggleTheme,
                    onOpenProfile = viewModel::openProfileModal,
                    onBrandClick = { navigateTo(ExecutiveDestination.Home.route) }
                )
            },
            bottomBar = {
                if (!useNavRail) {
                    Column {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            ExecutiveDestination.entries.forEach { destination ->
                                val selected = currentRoute == destination.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTo(destination.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                            contentDescription = stringResource(destination.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(destination.labelRes),
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(destination.testTag)
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        ExecutiveDestination.entries.forEach { destination ->
                            val selected = currentRoute == destination.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTo(destination.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                        contentDescription = stringResource(destination.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(destination.labelRes),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag(destination.testTag)
                            )
                        }
                    }
                    VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }

                Box(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = ExecutiveDestination.Home.route,
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 1120.dp)
                    ) {
                        composable(ExecutiveDestination.Home.route) {
                            HomeScreen(
                                onNavigateHome = { navigateTo(ExecutiveDestination.Home.route) },
                                onNavigateToCareer = { navigateTo(ExecutiveDestination.Career.route) },
                                onNavigateToExpertise = { navigateTo(ExecutiveDestination.Expertise.route) },
                                onNavigateToTestimonials = { navigateTo(ExecutiveDestination.Testimonials.route) },
                                onNavigateToConnect = { navigateTo(ExecutiveDestination.Connect.route) },
                                onOpenProfile = viewModel::openProfileModal,
                                onOpenTestimonialDetail = viewModel::openTestimonialDetail
                            )
                        }
                        composable(ExecutiveDestination.Career.route) {
                            CareerScreen(
                                onOpenProfile = viewModel::openProfileModal,
                                onNavigateHome = { navigateTo(ExecutiveDestination.Home.route) },
                                onNavigateToCareer = { navigateTo(ExecutiveDestination.Career.route) },
                                onNavigateToExpertise = { navigateTo(ExecutiveDestination.Expertise.route) },
                                onNavigateToTestimonials = { navigateTo(ExecutiveDestination.Testimonials.route) },
                                onNavigateToConnect = { navigateTo(ExecutiveDestination.Connect.route) }
                            )
                        }
                        composable(ExecutiveDestination.Expertise.route) {
                            ExpertiseScreen(
                                onNavigateHome = { navigateTo(ExecutiveDestination.Home.route) },
                                onNavigateToCareer = { navigateTo(ExecutiveDestination.Career.route) },
                                onNavigateToExpertise = { navigateTo(ExecutiveDestination.Expertise.route) },
                                onNavigateToTestimonials = { navigateTo(ExecutiveDestination.Testimonials.route) },
                                onNavigateToConnect = { navigateTo(ExecutiveDestination.Connect.route) }
                            )
                        }
                        composable(ExecutiveDestination.Testimonials.route) {
                            TestimonialsScreen(
                                uiState = uiState,
                                onSelectCategory = viewModel::selectCategory,
                                onToggleSavedOnly = viewModel::setShowSavedOnly,
                                onSearchQueryChange = viewModel::updateSearchQuery,
                                onResetFilters = viewModel::resetFilters,
                                onToggleSaveTestimonial = viewModel::toggleSaved,
                                onOpenTestimonialDetail = viewModel::openTestimonialDetail,
                                onNavigateHome = { navigateTo(ExecutiveDestination.Home.route) },
                                onNavigateToCareer = { navigateTo(ExecutiveDestination.Career.route) },
                                onNavigateToExpertise = { navigateTo(ExecutiveDestination.Expertise.route) },
                                onNavigateToTestimonials = { navigateTo(ExecutiveDestination.Testimonials.route) },
                                onNavigateToConnect = { navigateTo(ExecutiveDestination.Connect.route) }
                            )
                        }
                        composable(ExecutiveDestination.Connect.route) {
                            ConnectScreen(
                                onNavigateHome = { navigateTo(ExecutiveDestination.Home.route) },
                                onNavigateToCareer = { navigateTo(ExecutiveDestination.Career.route) },
                                onNavigateToExpertise = { navigateTo(ExecutiveDestination.Expertise.route) },
                                onNavigateToTestimonials = { navigateTo(ExecutiveDestination.Testimonials.route) },
                                onNavigateToConnect = { navigateTo(ExecutiveDestination.Connect.route) },
                                onShowSnackbar = { msg ->
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar(msg)
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    if (uiState.showProfileModal) {
        ExecutiveProfileDialog(
            onDismiss = viewModel::closeProfileModal
        )
    }

    val selectedDetail = uiState.selectedTestimonialForDetail
    if (selectedDetail != null) {
        TestimonialDetailDialog(
            testimonial = selectedDetail,
            isSaved = selectedDetail.id in uiState.savedIds,
            onToggleSave = { viewModel.toggleSaved(selectedDetail.id) },
            onDismiss = viewModel::closeTestimonialDetail
        )
    }
}
