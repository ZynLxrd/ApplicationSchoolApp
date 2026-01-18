@file:OptIn(ExperimentalMaterialApi::class)

package com.example.applicationschoolapp.presentation.screens.leader

import android.annotation.SuppressLint
import android.widget.Space
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.BottomSheetValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.ModalBottomSheetLayout
import androidx.compose.material.ModalBottomSheetState
import androidx.compose.material.ModalBottomSheetValue
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.rememberBottomSheetScaffoldState
import androidx.compose.material.rememberBottomSheetState
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.data.api.model.Application
import com.example.applicationschoolapp.data.api.model.ApplicationHistory
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.screens.admin.UserCard
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.ui.theme.TopBarBGColor
import com.example.applicationschoolapp.utils.func.getLeadersByDepartment
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun DistributeApplicationScreen(
    navHostController: NavHostController,
    viewModel: MainViewModel,
    applicationId: Int?
) {
    val application =
        viewModel.allApplicationResponse.value?.data?.firstOrNull { it.idApplication == applicationId }
    val nameDepartment =
        viewModel.allDepartmentResponse.value?.data?.firstOrNull { it.idDepartment == application?.departmentId }?.departmentName
    val bottomSheetState =
        androidx.compose.material.rememberModalBottomSheetState(initialValue = ModalBottomSheetValue.Hidden)

    val scope = rememberCoroutineScope()
    val toast = Toast.makeText(LocalContext.current, "Заявка отправлена", Toast.LENGTH_LONG)


    ModalBottomSheetLayout(
        sheetState = bottomSheetState,
        sheetElevation = 5.dp,
        sheetShape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
        sheetContent = {
            BottomSheetContent(
                departmentName = nameDepartment.toString(),
                viewModel = viewModel,
                navController = navHostController,
                bottomSheetState = bottomSheetState,
                scope = scope,
                application = application
            )
        }
    ) {
        Spacer(modifier = Modifier.height(100.dp))
        Column(
            Modifier
                .fillMaxSize()
                .background(MenuBGColor),
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            val address =
                viewModel.allAddressResponse.value?.data?.firstOrNull { it.idAddress == application?.addressId }
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Кабинет: ${application?.cabinet.toString()}\nАдрес: ${address?.addressName}",
                    style = TextStyle(
                        color = SelectedItemColor,
                        fontSize = 22.sp,
                        FontWeight.Medium
                    )
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Описание проблемы: \n ${application?.applicationDescription.toString()}",
                    style = TextStyle(
                        color = SelectedItemColor,
                        fontSize = 22.sp,
                        FontWeight.Medium
                    )
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedButton(
                onClick = {
                    scope.launch {
                        bottomSheetState.show()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text(text = "Направить заявку")
            }
        }
    }
}


@OptIn(ExperimentalMaterialApi::class)
@Composable
fun BottomSheetContent(
    departmentName: String,
    viewModel: MainViewModel,
    navController: NavController,
    bottomSheetState: ModalBottomSheetState,
    scope: CoroutineScope,
    application: Application?
) {
    val users = getLeadersByDepartment(departmentName, viewModel, "Мастер")
    LazyColumn(
        modifier = Modifier.background(MenuBGColor)
    ) {
        item {
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(MenuBGColor),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Получатель заявки: ", style = TextStyle(
                        color = SelectedItemColor,
                        fontSize = 22.sp
                    )
                )
            }
        }
        item {
            Spacer(Modifier.height(30.dp))
        }
        items(users) { user ->
            UserCardDistribution(
                user = user,
                navController = navController,
                bottomSheetState = bottomSheetState,
                scope = scope,
                viewModel,
                application = application
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun UserCardDistribution(
    user: User,
    navController: NavController,
    bottomSheetState: ModalBottomSheetState,
    scope: CoroutineScope,
    viewModel: MainViewModel,
    application: Application?
) {
    val toast = Toast.makeText(LocalContext.current, "Заявка отправлена", Toast.LENGTH_LONG)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        ElevatedCard(
            onClick = {
                scope.launch {
                    bottomSheetState.hide()
                    toast.show()
                    navController.navigate(AppNavigation.LeaderScreens.AllLeaderApplications.route)
                }
                if (application != null) {
                    viewModel.postApplicationHistory(
                        ApplicationHistory(
                            applicationChangeDate = "2019-01-06T17:16:40",
                            userId = user.idUser,
                            statusId = 1,
                            applicationId = application.idApplication,
                            applicationChangeType = "Создана и отправлена пользователю ${user.userSurname + user.userName}"
                        )
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(75.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MenuBGColor)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.unavatar),
                    contentDescription = null,
                    modifier = Modifier
                        .align(
                            Alignment.CenterStart
                        )
                        .padding(start = 20.dp)
                        .size(48.dp)
                        .clip(CircleShape)
                )
                Text(
                    text = "${user.userSurname} ${user.userName}",
                    modifier = Modifier.align(
                        Alignment.Center
                    ),
                    style = TextStyle(color = Color.Cyan, fontSize = 22.sp)
                )
                androidx.compose.material.Icon(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    imageVector = Icons.Filled.ArrowForwardIos,
                    contentDescription = null,
                    tint = SelectedItemColor
                )
            }
        }
    }
}