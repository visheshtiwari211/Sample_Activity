package com.example.sample_activity.ui.theme.screens

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.sample_activity.viewmodel.MainViewModel

const val USER_DETAIL_SCREEN_ROUTE = "user_detail_screen_route/{job}/{email}"

fun NavController.navigateToUserDetailScreen(
    navOption: NavOptions? = null,
    job: String,
    email: String
) {
    this.navigate(
        "user_detail_screen_route/$job/$email",
        navOption
    )
}

fun NavGraphBuilder.UserDetailScreenNavigation(
    viewModel: MainViewModel,
) {
    composable(
        route = USER_DETAIL_SCREEN_ROUTE,
        arguments = listOf(
            navArgument("job") { type = NavType.StringType },
            navArgument("email") { type = NavType.StringType}
        ),
    ) {
        val job = it.arguments?.getString("job") ?: ""
        val email = it.arguments?.getString("email") ?: ""
        UserDetailScreen(job = job, email = email)
    }
}