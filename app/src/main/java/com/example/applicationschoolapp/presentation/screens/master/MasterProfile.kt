package com.example.applicationschoolapp.presentation.screens.master

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.nav.graph.BottomBarMaster
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.utils.MyTopAppBar
import com.example.applicationschoolapp.utils.func.logout

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MasterProfileScreen(viewModel: MainViewModel, navController: NavHostController) {
    Scaffold(
        bottomBar = { BottomBarMaster(navController = navController) },
        topBar = { MyTopAppBar {
            logout()
        }}
    ) {
        Text("Профиль мастера")
    }
}