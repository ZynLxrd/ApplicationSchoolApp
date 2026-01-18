package com.example.applicationschoolapp.presentation.screens.master

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.data.api.model.Application
import com.example.applicationschoolapp.data.api.model.ApplicationHistory
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.card.ApplicationCard
import com.example.applicationschoolapp.presentation.navigation.BottomBarScreen
import com.example.applicationschoolapp.presentation.screens.admin.SearchWidget
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.func.getOnlyAwaitApplicationHistories
import com.example.applicationschoolapp.utils.func.getOnlyCompletedApplicationHistories
import com.example.applicationschoolapp.utils.func.getOnlyMyApplications
import com.example.applicationschoolapp.utils.func.getOnlyMyApplicationsHistories
import com.example.applicationschoolapp.utils.func.getUsers

@Composable
fun CompletedApplicationsScreen(viewModel: MainViewModel, navController: NavHostController) {

    val userId = getUsers()?.idUser
    val myapl = getOnlyMyApplicationsHistories(viewModel, userId)
    val applications = getOnlyAwaitApplicationHistories(viewModel, myapl)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MenuBGColor)
    ) {
        SearchWidget(
            query = "",
            onQueryChange = {},
            onSearchAction = { /*TODO*/ },
            modifier = Modifier.fillMaxWidth()
        )

        applications?.let { ApplicationsList(applications = it, navController = navController, viewModel) }
    }
}

@Composable
fun ApplicationsList(applications: List<ApplicationHistory>, navController: NavHostController, viewModel: MainViewModel) {
    LazyColumn  {
        items(applications) { application ->
            com.example.applicationschoolapp.presentation.screens.master.ApplicationCard(
                applicationHistory = application,
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplicationCard(applicationHistory: ApplicationHistory, navController: NavController, viewModel: MainViewModel) {
    val application = viewModel.allApplicationResponse.value?.data?.firstOrNull { it.idApplication == applicationHistory.applicationId }
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        ElevatedCard(
            onClick = {
                navController.navigate(AppNavigation.MasterScreens.ApplicationInfo.passId(application?.idApplication))
            },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(75.dp)
                .padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MenuBGColor)
            ) {

                androidx.compose.material3.Text(
                    text = application?.applicationDescription.toString(),
                    modifier = Modifier.align(
                        Alignment.Center
                    ),
                    style = TextStyle(color = Color.Cyan, fontSize = 22.sp)
                )
                Icon(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    imageVector = Icons.Filled.ArrowForwardIos,
                    contentDescription = null,
                    tint = SelectedItemColor
                )
            }
        }
    }
}


