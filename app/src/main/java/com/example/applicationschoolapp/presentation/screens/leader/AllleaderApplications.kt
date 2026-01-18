package com.example.applicationschoolapp.presentation.screens.leader

import android.annotation.SuppressLint
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.nav.graph.BottomBarLeader
import com.example.applicationschoolapp.presentation.card.ApplicationCard
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.utils.func.getOnlyMyApplications
import com.example.applicationschoolapp.utils.func.getUsers

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AllLeaderApplicationScreen(navHostController: NavHostController, viewModel: MainViewModel) {
    val userId = getUsers()?.idUser
    val applications = getOnlyMyApplications(viewModel, userId)
    Scaffold(
        bottomBar = { BottomBarLeader(navController = navHostController)}
    ) {
        LazyColumn {
            items(applications) {application ->
                ApplicationCard(navController = navHostController, application = application)
            }
        }
    }
}