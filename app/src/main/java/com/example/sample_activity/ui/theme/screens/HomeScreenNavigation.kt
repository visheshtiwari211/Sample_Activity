package com.example.sample_activity.ui.theme.screens

import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.sample_activity.viewmodel.MainViewModel

const val HOME_SCREEN_GRAPH = "home_screen_graph"
const val HOME_SCREEN_ROUTE = "home_screen_route"

fun NavController.navigateToHomeScreen(
    navOption: NavOptions? = null
) {
    this.navigate(
        HOME_SCREEN_ROUTE,
        navOption
    )
}

fun NavGraphBuilder.HomeScreenGraph(
    viewModel: MainViewModel,
    onUserItemClicked: (String, String) -> Unit
) {
    navigation(
        route = HOME_SCREEN_GRAPH,
        startDestination = HOME_SCREEN_ROUTE
    ) {
        composable(
            route = HOME_SCREEN_ROUTE
        ) {
            HomeScreen(viewModel = viewModel, onUserItemClicked = onUserItemClicked)
        }

        UserDetailScreenNavigation(viewModel)
    }
}