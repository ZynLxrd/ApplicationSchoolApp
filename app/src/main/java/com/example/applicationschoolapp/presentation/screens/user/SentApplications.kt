package com.example.applicationschoolapp.presentation.screens.user

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.nav.graph.BottomBarUser
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.utils.func.getOnlyMyApplications

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun SentApplications(viewModel: MainViewModel, navHostController: NavHostController) {
    val applicationHistories = viewModel.allApplicationHistory.value?.data
    Scaffold(
        bottomBar = { BottomBarUser(navController = navHostController) }
    ) {

    }
}