package com.example.applicationschoolapp.nav.graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.screens.norole.NoRoleProfileScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel

fun NavGraphBuilder.noRoleNavGraph(
    navHostController: NavHostController,
    viewModel: MainViewModel
) {
    navigation(
        route = AppNavigation.NoRoleScreens.route,
        startDestination = AppNavigation.NoRoleScreens.NoRoleProfile.route
    ) {
        composable(
            route = AppNavigation.NoRoleScreens.NoRoleProfile.route
        ) {
            NoRoleProfileScreen(
                navController = navHostController,
                viewModel = viewModel
            )
        }
    }
}