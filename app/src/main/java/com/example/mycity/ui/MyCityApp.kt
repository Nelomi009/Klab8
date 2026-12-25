package com.example.mycity.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mycity.data.MyCityDataProvider
import com.example.mycity.model.Category

enum class MyCityScreen {
    Home,
    PlaceList,
    Detail
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityAppBar(
    title: String,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(text = title) },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Назад"
                    )
                }
            }
        }
    )
}

@Composable
fun MyCityApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    val viewModel: MyCityViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentScreen = MyCityScreen.valueOf(
        backStackEntry?.destination?.route ?: MyCityScreen.Home.name
    )

    val placesInCategory = MyCityDataProvider.allPlaces.filter { it.category == uiState.currentCategory }
    val activePlace = uiState.selectedPlace?.takeIf { it.category == uiState.currentCategory }
        ?: placesInCategory.firstOrNull()

    val isExpanded = windowSize == WindowWidthSizeClass.Expanded
    val isMedium = windowSize == WindowWidthSizeClass.Medium

    val topBarTitle = when {
        isExpanded -> "Мой Город (Кемерово) — ${getCategoryName(uiState.currentCategory)}"
        isMedium -> when (currentScreen) {
            MyCityScreen.Home -> "Мой Город (Кемерово)"
            else -> getCategoryName(uiState.currentCategory)
        }
        else -> when (currentScreen) {
            MyCityScreen.Home -> "Мой Город (Кемерово)"
            MyCityScreen.PlaceList -> getCategoryName(uiState.currentCategory)
            MyCityScreen.Detail -> uiState.selectedPlace?.name ?: "Подробности"
        }
    }

    Scaffold(
        topBar = {
            MyCityAppBar(
                title = topBarTitle,
                canNavigateBack = !isExpanded && navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        when (windowSize) {
            WindowWidthSizeClass.Expanded -> {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    CategoryListScreen(
                        categories = Category.entries,
                        onCategoryClick = { category ->
                            viewModel.updateCurrentCategory(category)
                            val firstPlace = MyCityDataProvider.allPlaces.firstOrNull { it.category == category }
                            if (firstPlace != null) {
                                viewModel.updateSelectedPlace(firstPlace)
                            }
                        },
                        modifier = Modifier.weight(0.8f)
                    )
                    PlaceListScreen(
                        places = placesInCategory,
                        onPlaceClick = { viewModel.updateSelectedPlace(it) },
                        modifier = Modifier.weight(1f)
                    )
                    if (activePlace != null) {
                        PlaceDetailScreen(
                            place = activePlace,
                            onBackPressed = {},
                            isFullScreen = false,
                            modifier = Modifier.weight(1.2f)
                        )
                    }
                }
            }

            WindowWidthSizeClass.Medium -> {
                NavHost(
                    navController = navController,
                    startDestination = MyCityScreen.Home.name,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable(route = MyCityScreen.Home.name) {
                        CategoryListScreen(
                            categories = Category.entries,
                            onCategoryClick = { category ->
                                viewModel.updateCurrentCategory(category)
                                val firstPlace = MyCityDataProvider.allPlaces.firstOrNull { it.category == category }
                                if (firstPlace != null) {
                                    viewModel.updateSelectedPlace(firstPlace)
                                }
                                navController.navigate(MyCityScreen.PlaceList.name)
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    composable(route = MyCityScreen.PlaceList.name) {
                        Row(modifier = Modifier.fillMaxSize()) {
                            PlaceListScreen(
                                places = placesInCategory,
                                onPlaceClick = { viewModel.updateSelectedPlace(it) },
                                modifier = Modifier.weight(1f)
                            )
                            if (activePlace != null) {
                                PlaceDetailScreen(
                                    place = activePlace,
                                    onBackPressed = {},
                                    isFullScreen = false,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            else -> {
                NavHost(
                    navController = navController,
                    startDestination = MyCityScreen.Home.name,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable(route = MyCityScreen.Home.name) {
                        CategoryListScreen(
                            categories = Category.entries,
                            onCategoryClick = {
                                viewModel.updateCurrentCategory(it)
                                navController.navigate(MyCityScreen.PlaceList.name)
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    composable(route = MyCityScreen.PlaceList.name) {
                        PlaceListScreen(
                            places = placesInCategory,
                            onPlaceClick = {
                                viewModel.updateSelectedPlace(it)
                                navController.navigate(MyCityScreen.Detail.name)
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    composable(route = MyCityScreen.Detail.name) {
                        uiState.selectedPlace?.let { place ->
                            PlaceDetailScreen(
                                place = place,
                                onBackPressed = { navController.navigateUp() },
                                isFullScreen = true,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }
    }
}