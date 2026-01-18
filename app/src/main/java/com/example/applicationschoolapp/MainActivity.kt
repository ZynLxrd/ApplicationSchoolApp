package com.example.applicationschoolapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.applicationschoolapp.nav.SetupNavGraph
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.ApplicationSchoolAppTheme
import dagger.hilt.android.AndroidEntryPoint
import io.paperdb.Paper


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Paper.init(applicationContext)

        // Create the AppContext CompositionLocalProvider
        setContent {
            ApplicationSchoolAppTheme {
                /*// A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    MainScreen(mainViewModel = mainViewModel, loginViewModel = loginViewModel)
                }*/
                Surface(modifier = Modifier.fillMaxSize()) {
                    SetupNavGraph(
                        navHostController = rememberNavController(),
                        viewModel = mainViewModel
                    )
                }
            }
        }
    }
}



