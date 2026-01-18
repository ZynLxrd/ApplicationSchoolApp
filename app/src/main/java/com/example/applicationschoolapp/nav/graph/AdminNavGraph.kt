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
import com.example.applicationschoolapp.presentation.screens.admin.AdminProfileScreen
import com.example.applicationschoolapp.presentation.screens.admin.AllUsers
import com.example.applicationschoolapp.presentation.screens.admin.UserInfo
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.utils.PERSON_ID_ARGUMENT
import com.example.applicationschoolapp.utils.PERSON_LOGIN_ARGUMENT

fun NavGraphBuilder.adminNavGraph(
    navHostController: NavHostController,
    viewModel: MainViewModel
) {
    navigation(
        route = AppNavigation.AdminScreens.route,
        startDestination = AppNavigation.AdminScreens.AllTheUsers.route
    ) {
        composable(
            route = AppNavigation.AdminScreens.AllTheUsers.route
        ) {
            AllUsers(viewModel = viewModel, navHostController = navHostController)
        }
        composable(
            route = AppNavigation.AdminScreens.UserInfo.route,
            arguments = listOf(navArgument(PERSON_ID_ARGUMENT) {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            UserInfo(
                viewModel = viewModel,
                navHostController = navHostController,
                userId = backStackEntry.arguments?.getInt(
                    PERSON_ID_ARGUMENT
                )
            )
        }
        composable(
            route = AppNavigation.AdminScreens.AdminProfile.route
        )
        {
            AdminProfileScreen(
                navController = navHostController,
                viewModel = viewModel
            )
        }
    }
}


@Composable
fun BottomBarAdmin(navController: NavHostController) {
    val screens = listOf(
        AppNavigation.AdminScreens.AllTheUsers,
        AppNavigation.AdminScreens.AdminProfile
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