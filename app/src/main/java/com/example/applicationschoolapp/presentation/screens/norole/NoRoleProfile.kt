package com.example.applicationschoolapp.presentation.screens.norole

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.utils.MyTopAppBar
import com.example.applicationschoolapp.utils.func.logout

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun NoRoleProfileScreen(navController: NavHostController, viewModel: MainViewModel) {
    Scaffold(
        bottomBar = {},
        topBar = { MyTopAppBar {
            logout()
        }}
    ) {
        Text(text = "NoRole Screen")
    }
}