package com.example.applicationschoolapp.nav.graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.screens.auth.OpeningScreen
import com.example.applicationschoolapp.presentation.screens.auth.Login
import com.example.applicationschoolapp.presentation.screens.auth.PersonData
import com.example.applicationschoolapp.presentation.screens.auth.Registration
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.utils.PERSON_LOGIN_ARGUMENT
import com.example.applicationschoolapp.utils.PERSON_PASSWORD_ARGUMENT

fun NavGraphBuilder.accountNavGraph(
    navHostController: NavHostController,
    viewModel: MainViewModel
) {
    navigation(
        route = AppNavigation.Auth.route,
        startDestination = AppNavigation.Auth.OpeningScreen.route
    ) {
        composable(
            route = AppNavigation.Auth.OpeningScreen.route
        ) {
            OpeningScreen(viewModel = viewModel, navController = navHostController)
        }
        composable(
            route = AppNavigation.Auth.SignUp.route
        ) {
            Registration(viewModel = viewModel, navController = navHostController)
        }
        composable(
            route = AppNavigation.Auth.Login.route
        ) {
            Login(viewModel = viewModel, navController = navHostController)
        }
        composable(
            route = AppNavigation.Auth.PersonData.route,
            arguments = listOf(navArgument(
                PERSON_LOGIN_ARGUMENT
            ) {
                type = NavType.StringType
            },
                navArgument(
                    PERSON_PASSWORD_ARGUMENT
                ) {
                    type = NavType.StringType
                })
        ) { backStackEntry ->
            backStackEntry.arguments?.getString(
                PERSON_LOGIN_ARGUMENT
            )?.let {
                PersonData(
                    viewModel = viewModel,
                    navController = navHostController,
                    userLogin = it,
                    userPassword = backStackEntry.arguments?.getString(PERSON_PASSWORD_ARGUMENT)!!
                )
            }
        }
    }
}