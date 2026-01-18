package com.example.applicationschoolapp.presentation.screens.settings

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.applicationschoolapp.presentation.navigation.BottomBarScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun Settings(navController: NavController, viewModel: MainViewModel) {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(MenuBGColor)) {
        Bar(navController = navController)
        SettingsEcommerce(navController = navController)
    }
}



@Composable
fun Bar(navController: NavController) {
    TopAppBar(
        title = {
            Text(text = "Настройки", color = SelectedItemColor)
        },
        navigationIcon = {
            IconButton(onClick = {
                navController.navigate(route = BottomBarScreen.Profile.route)
            }) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Go Back From Settings Profile Icon",
                    tint = SelectedItemColor
                )
            }
        },
        backgroundColor = MenuBGColor,
    )
}
private val optionsList: ArrayList<SettingsOptionsData> = ArrayList()
@Composable
fun SettingsEcommerce(
    context: Context = LocalContext.current.applicationContext,
    navController: NavController
) {

    // This indicates if the optionsList has data or not
    // Initially, the list is empty. So, its value is false.
    var listPrepared by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(Unit) {
        withContext(Dispatchers.Default) {
            optionsList.clear()
            // Add the data to optionsList
            prepareOptionsData()
            listPrepared = true
        }
    }
    if (listPrepared) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            items(optionsList) { item ->
                SettingsOptionsItemStyle(item = item, context = context, navController = navController)
            }
        }
    }
}



@Composable
private fun SettingsOptionsItemStyle(
    item: SettingsOptionsData,
    context: Context,
    navController: NavController
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(text = item.title)
    }
}

private fun prepareOptionsData() {

    val appIcons = Icons.Outlined

    optionsList.add(
        SettingsOptionsData(
            title = "Шрифт",
            icon = Icons.Outlined.KeyboardArrowRight
        )
    )
    optionsList.add(
        SettingsOptionsData(
            title = "Тема",
            icon = Icons.Outlined.KeyboardArrowRight
        )
    )
    optionsList.add(
        SettingsOptionsData(
            title = "Язык",
            icon = Icons.Outlined.KeyboardArrowRight
        )
    )

}

data class SettingsOptionsData(
    val title: String,
    val icon: ImageVector,
)