/*
package com.example.applicationschoolapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.applicationschoolapp.presentation.screens.*
import com.example.applicationschoolapp.presentation.screens.master.AwaitApplicationsScreen
import com.example.applicationschoolapp.presentation.screens.master.CompletedApplicationsScreen
import com.example.applicationschoolapp.presentation.screens.master.TodayApplicationsScreen
import com.example.applicationschoolapp.presentation.screens.auth.Login
import com.example.applicationschoolapp.presentation.screens.auth.OpeningScreen
import com.example.applicationschoolapp.presentation.screens.auth.PersonData
import com.example.applicationschoolapp.presentation.screens.auth.Registration
import com.example.applicationschoolapp.presentation.screens.master.AboutApplications
import com.example.applicationschoolapp.presentation.screens.master.AllApplications
import com.example.applicationschoolapp.presentation.screens.master.ApplicationInfo
import com.example.applicationschoolapp.presentation.screens.master.SendApplication
import com.example.applicationschoolapp.presentation.viewmodel.LoginViewModel
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.utils.PERSON_ID_ARGUMENT


@Composable
fun BottomNavGraph(navController: NavHostController, mainViewModel: MainViewModel, loginViewModel: LoginViewModel) {
    NavHost(
        navController = navController,
        startDestination = BottomBarScreen.OpeningScreen.route
    ) {
        composable(
            route = BottomBarScreen.Profile.route, arguments = listOf(navArgument(
                PERSON_ID_ARGUMENT
            ) {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            ProfileScreen(
                navController = navController,
                viewModel = mainViewModel,
                userId = backStackEntry.arguments?.getInt(
                    PERSON_ID_ARGUMENT
                )
            )
        }
        composable(route = BottomBarScreen.AboutApplications.route) {
            AboutApplications(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.AllApplications.route) {
            AllApplications(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.Login.route) {
            Login(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.OpeningScreen.route) {
            OpeningScreen(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.Registration.route) {
            Registration(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.Settings.route) {
            Settings(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.ApplicationInfo.route) {
            ApplicationInfo(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.SendApplication.route) {
            SendApplication(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.PersonalInfo.route) {
            PersonalInfo(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.CompletedApplications.route) {
            CompletedApplicationsScreen(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.TodayApplications.route) {
            TodayApplicationsScreen(viewModel = mainViewModel, navController = navController)
        }
        composable(route = BottomBarScreen.AwaitApplications.route) {
            AwaitApplicationsScreen(viewModel = mainViewModel, navController = navController)
        }
        composable(
            route = BottomBarScreen.PersonData.route, arguments = listOf(navArgument(
                PERSON_ID_ARGUMENT
            ) {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            PersonData(
                navController = navController, viewModel = mainViewModel,
                userId = backStackEntry.arguments?.getInt(PERSON_ID_ARGUMENT)
            )
        }
    }


    */
/*
        composable(route = BottomBarScreen.Home.route) {
            NewHomeScreen(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.Profile.route) {
            ProfileScreen(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.Settings.route) {
            SettingsScreen(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.Registration.route) {
            RegistrationScreen(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.Login.route) {
            LoginScreen(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.AddUser.route) {
            AddScreen(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.Info.route + "/{${Constants.Keys.ID}}") { backStackEntry ->
            InfoScreen(
                navController = navController, viewModel = mainViewModel,
                userId = backStackEntry.arguments?.getString(Constants.Keys.ID)
            )
        }
        composable(route = BottomBarScreen.SignUp.route) {
            SignUpScreen(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.SendApplication.route) {
            SendApplication(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.Chat.route) {
            Chat(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.ProfileSettings.route) {
            EditProfile(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.AllChats.route) {
            AllChatsScreen(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.AccountSettings.route) {
            AccountSettings(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.NotificationSettings.route) {
            NotificationSettings(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.AboutApplications.route) {
            AboutApplications(navController = navController, viewModel = mainViewModel)
        }
        composable(route = BottomBarScreen.ApplicationInfo.route + "/{${Constants.Keys.ID}}") { backStackEntry ->
            ApplicationInfo(navController = navController, viewModel = mainViewModel,
                userId = backStackEntry.arguments?.getString(Constants.Keys.ID))
        }*//*

}
*/
