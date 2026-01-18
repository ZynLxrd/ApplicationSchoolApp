package com.example.applicationschoolapp.nav.graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.screens.settings.LoginPasswordChangeScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel

fun NavGraphBuilder.settingsNavGraph(
    navHostController: NavHostController,
    viewModel: MainViewModel
) {
    navigation(
        route = AppNavigation.SettingsScreens.route,
        startDestination = AppNavigation.SettingsScreens.LoginPasswordChange.route
    ) {
        composable(
            route = AppNavigation.SettingsScreens.LoginPasswordChange.route
        ) {
            LoginPasswordChangeScreen(navHostController, viewModel)
        }
    }
}