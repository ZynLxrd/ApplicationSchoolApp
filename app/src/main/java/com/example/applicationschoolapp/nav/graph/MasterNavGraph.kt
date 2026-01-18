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
import com.example.applicationschoolapp.presentation.screens.ProfileScreen
import com.example.applicationschoolapp.presentation.screens.master.ApplicationInfo
import com.example.applicationschoolapp.presentation.screens.master.AboutApplications
import com.example.applicationschoolapp.presentation.screens.master.AddApplication
import com.example.applicationschoolapp.presentation.screens.master.AwaitApplicationsScreen
import com.example.applicationschoolapp.presentation.screens.master.CompletedApplicationsScreen
import com.example.applicationschoolapp.presentation.screens.master.MasterProfileScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.PERSON_ID_ARGUMENT

fun NavGraphBuilder.masterNavGraph(
    navHostController: NavHostController,
    viewModel: MainViewModel
) {
    navigation(
        route = AppNavigation.MasterScreens.route,
        startDestination = AppNavigation.MasterScreens.AboutApplications.route
    ) {
        composable(
            route = AppNavigation.MasterScreens.AboutApplications.route
        ) {
            AboutApplications(viewModel = viewModel, navController = navHostController)
        }
        composable(
            route = AppNavigation.MasterScreens.ApplicationInfo.route,
            arguments = listOf(navArgument(PERSON_ID_ARGUMENT) {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            ApplicationInfo(
                viewModel = viewModel,
                navController = navHostController,
                applicationId = backStackEntry.arguments?.getInt(
                    PERSON_ID_ARGUMENT
                )
            )
        }
        composable(
            route = AppNavigation.MasterScreens.SendApplication.route
        ) {
            AddApplication(viewModel = viewModel, navController = navHostController)
        }
        composable(
            route = AppNavigation.MasterScreens.MasterProfile.route
        ) {
            MasterProfileScreen(
                navController = navHostController,
                viewModel = viewModel
            )
        }
        composable(
            route = AppNavigation.MasterScreens.CompletedApplications.route
        ) {
            CompletedApplicationsScreen(viewModel = viewModel, navController = navHostController)
        }
        composable(
            route = AppNavigation.MasterScreens.AwaitApplications.route
        ) {
            AwaitApplicationsScreen(viewModel = viewModel, navController = navHostController)
        }
    }
}

@Composable
fun BottomBarMaster(navController: NavHostController) {
    val screens = listOf(
        AppNavigation.MasterScreens.AboutApplications,
        AppNavigation.MasterScreens.MasterProfile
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

@Composable
fun RowScope.AddItem(
    screen: BottomBar,
    route: AppNavigation,
    currentDestination: NavDestination?,
    navController: NavHostController,
) {
    NavigationBarItem(
        label = {
            Text(text = screen.getTitle())
        },
        icon = {
            Icon(
                imageVector = screen.getIcon(),
                contentDescription = "Navigation Icon"
            )
        },
        selected = currentDestination?.hierarchy?.any {
            it.route == route.route
        } == true,
        colors = NavigationBarItemDefaults.colors(
            unselectedIconColor = Color.Black,
            unselectedTextColor = Color.Black,
            selectedIconColor = SelectedItemColor,
            selectedTextColor = SelectedItemColor
        ),
        onClick = {
            navController.navigate(route.route) {
                popUpTo(route.route)
//                launchSingleTop = true

            }
        }
    )
}
