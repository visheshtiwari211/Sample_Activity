package com.example.sample_activity.ui.theme.navhost

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import com.example.sample_activity.ui.theme.screens.HOME_SCREEN_GRAPH
import com.example.sample_activity.ui.theme.screens.HomeScreenGraph
import com.example.sample_activity.ui.theme.screens.navigateToUserDetailScreen
import com.example.sample_activity.viewmodel.MainViewModel

@Composable
fun AppScreeNavHost(modifier: Modifier = Modifier, appState: AppState, viewModel: MainViewModel) {
    val navHost = appState.navHostController

    NavHost(
        navController = navHost,
        startDestination = HOME_SCREEN_GRAPH,
        modifier = modifier
    ) {
        HomeScreenGraph(
            viewModel = viewModel,
            onUserItemClicked = {job, email ->
                navHost.navigateToUserDetailScreen(job = job, email = email)
        })
    }
}