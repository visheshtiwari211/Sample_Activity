package com.example.sample_activity.ui.theme.navhost

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

class AppState(val navHostController: NavHostController) {

}

@Composable
fun rememberAppState(modifier: Modifier = Modifier, navHostController: NavHostController = rememberNavController()): AppState {
    return remember(navHostController) {
        AppState(navHostController)
    }
}