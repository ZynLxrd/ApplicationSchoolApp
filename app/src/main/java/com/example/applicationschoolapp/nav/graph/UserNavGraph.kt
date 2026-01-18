package com.example.applicationschoolapp.nav.graph

import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.screens.ProfileScreen
import com.example.applicationschoolapp.presentation.screens.user.SendApplication
import com.example.applicationschoolapp.presentation.screens.user.UserProfileScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.utils.PERSON_ID_ARGUMENT

fun NavGraphBuilder.userNavGraph(
    navHostController: NavHostController,
    viewModel: MainViewModel
) {
    navigation(
        route = AppNavigation.UserScreens.route,
        startDestination = AppNavigation.UserScreens.AddApplication.route
    ) {
        composable(
            route = AppNavigation.UserScreens.AddApplication.route
        ) {
            SendApplication(viewModel = viewModel, navController = navHostController)
        }
        composable(
            route = AppNavigation.UserScreens.UserProfile.route
        ) {
           UserProfileScreen(
                navHostController = navHostController,
                viewModel = viewModel
            )
        }
    }
}


@Composable
fun BottomBarUser(navController: NavHostController) {
    val screens = listOf(
        AppNavigation.UserScreens.AddApplication,
        AppNavigation.UserScreens.UserProfile
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomBarDestination = screens.any { it.route == currentDestination?.route }
    if (bottomBarDestination) {
        NavigationBar(
            containerColor = MenuBGColor
        ) {
            screens.forEach { screen ->
                AddItem(
                    screen = screen,
                    route = screen,
                    currentDestination = currentDestination,
                    navController = navController
                )
            }
        }
    }
}