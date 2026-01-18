package com.example.applicationschoolapp.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.applicationschoolapp.nav.graph.accountNavGraph
import com.example.applicationschoolapp.nav.graph.adminNavGraph
import com.example.applicationschoolapp.nav.graph.leaderNavGraph
import com.example.applicationschoolapp.nav.graph.masterNavGraph
import com.example.applicationschoolapp.nav.graph.noRoleNavGraph
import com.example.applicationschoolapp.nav.graph.settingsNavGraph
import com.example.applicationschoolapp.nav.graph.userNavGraph
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.utils.func.getCurrentUserRole
import com.example.applicationschoolapp.utils.func.isLogin

@Composable
fun SetupNavGraph(
    navHostController: NavHostController,
    viewModel: MainViewModel
) {
    NavHost(
        navController = navHostController,
        startDestination =
        if (isLogin()) {
            when (getCurrentUserRole(viewModel)) {
                "Администратор" -> { AppNavigation.AdminScreens.route }
                "Мастер" -> { AppNavigation.MasterScreens.route }
                "Руководитель" -> { AppNavigation.LeaderScreens.route }
                "Без роли" -> { AppNavigation.NoRoleScreens.route }
                "Сотрудник" -> { AppNavigation.UserScreens.route }
                else -> { AppNavigation.Auth.route }
            }
        }
        else AppNavigation.Auth.route,
        /*AppNavigation.UserScreens.route,*/
        route = ROOT_ROUTE
    ) {
        accountNavGraph(navHostController, viewModel)
        adminNavGraph(navHostController, viewModel)
        masterNavGraph(navHostController, viewModel)
        noRoleNavGraph(navHostController, viewModel)
        userNavGraph(navHostController, viewModel)
        settingsNavGraph(navHostController, viewModel)
        leaderNavGraph(navHostController, viewModel)
    }
}