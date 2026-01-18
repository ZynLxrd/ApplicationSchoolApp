package com.example.applicationschoolapp.nav.graph

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.nav.BottomBar
import com.example.applicationschoolapp.presentation.screens.leader.AllLeaderApplicationScreen
import com.example.applicationschoolapp.presentation.screens.leader.DistributeApplicationScreen
import com.example.applicationschoolapp.presentation.screens.leader.LeaderProfileScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.PERSON_ID_ARGUMENT

fun NavGraphBuilder.leaderNavGraph(
    navHostController: NavHostController,
    viewModel: MainViewModel
) {
    navigation(
        route = AppNavigation.LeaderScreens.route,
        startDestination = AppNavigation.LeaderScreens.AllLeaderApplications.route
    ) {
        composable(
            route = AppNavigation.LeaderScreens.AllLeaderApplications.route
        ) {
            AllLeaderApplicationScreen(navHostController, viewModel)
        }
        composable(
            route = AppNavigation.LeaderScreens.DistributeApplication.route,
            arguments = listOf(navArgument(PERSON_ID_ARGUMENT) {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            DistributeApplicationScreen(
                navHostController, viewModel, applicationId = backStackEntry.arguments?.getInt(
                    PERSON_ID_ARGUMENT
                )
            )
        }
        composable(
            route = AppNavigation.LeaderScreens.LeaderProfile.route
        ) {
            LeaderProfileScreen(navHostController, viewModel)
        }
    }
}

@Composable
fun BottomBarLeader(navController: NavHostController) {
    val screens = listOf(
        AppNavigation.LeaderScreens.AllLeaderApplications,
        AppNavigation.LeaderScreens.LeaderProfile
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomBarDestination = screens.any { it.route == currentDestination?.route }
    if (bottomBarDestination) {
        NavigationBar(
            containerColor = MenuBGColor,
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
