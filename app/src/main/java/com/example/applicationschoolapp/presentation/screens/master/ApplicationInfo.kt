package com.example.applicationschoolapp.presentation.screens.master

import android.annotation.SuppressLint
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.data.api.model.Address
import com.example.applicationschoolapp.data.api.model.Application
import com.example.applicationschoolapp.data.api.model.Department
import com.example.applicationschoolapp.data.api.model.Employee
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.nav.graph.BottomBarMaster
import com.example.applicationschoolapp.presentation.navigation.BottomBarScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun ApplicationInfo(
    viewModel: MainViewModel,
    navController: NavHostController,
    applicationId: Int?
) {
    val application =
        viewModel.allApplicationResponse.value?.data?.firstOrNull { it.idApplication == applicationId }
    val user =
        viewModel.allUserResponse.value?.data?.firstOrNull { it.idUser == application?.userId }
    val employee =
        viewModel.allEmployeeResponse.value?.data?.firstOrNull { it.userId == user?.idUser }
    val department =
        viewModel.allDepartmentResponse.value?.data?.firstOrNull { it.idDepartment == employee?.departmentId }
    val address =
        viewModel.allAddressResponse.value?.data?.firstOrNull { it.idAddress == application?.addressId }
    Scaffold(
        bottomBar = { BottomBarMaster(navController = navController) }
    ) {
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MenuBGColor)
            .verticalScroll(rememberScrollState()),
    ) {
        TopBar(navController = navController)
        Spacer(modifier = Modifier.height(30.dp))
        UserLayer(user, department, address)
        Spacer(modifier = Modifier.height(40.dp))
        DescriptionLayer(application)
        Spacer(modifier = Modifier.height(40.dp))
        DoneButtonLayer(navController)
        Spacer(modifier = Modifier.height(30.dp))
        /* ToChatButtonLayer(navController)*/
        Spacer(modifier = Modifier.height(100.dp))
    }
}


@Composable
fun TopBar(navController: NavController) {
    TopAppBar(
        title = {
            Text(text = "Информация о заявке", color = SelectedItemColor)
        },
        navigationIcon = {
            IconButton(onClick = {
                navController.navigate(AppNavigation.MasterScreens.AboutApplications.route)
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

@Composable
fun UserLayer(user: User?, department: Department?, address: Address?) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Spacer(modifier = Modifier.width(16.dp))
        Image(
            painter = painterResource(R.drawable.unavatar),
            contentDescription = "Avatar",
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column() {
            Text(
                text = user?.userSurname + " " + user?.userName,
                fontSize = 17.sp,
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = department?.departmentName + "\n" + address?.addressName,
                fontSize = 17.sp,
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun DescriptionLayer(application: Application?) {
    Text(
        text = application?.applicationDescription.toString(),
        color = Color.White
    )
}

@Composable
fun DoneButtonLayer(navController: NavController) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Button(
            modifier = Modifier
                .width(280.dp)
                .clip(RoundedCornerShape(50))
                .border(1.dp, SelectedItemColor, RoundedCornerShape(50)),
            onClick = {
                //
            },
            colors = ButtonDefaults.buttonColors(backgroundColor = SelectedItemColor)
        ) {
            Text(
                text = "Приступить к выполнению", style = TextStyle(
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

/*
@Composable
fun ToChatButtonLayer(navController: NavController) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Button(
            modifier = Modifier
                .width(280.dp)
                .clip(RoundedCornerShape(50))
                .border(1.dp, SelectedItemColor, RoundedCornerShape(50)),
            onClick = {
                navController.navigate(AppNavigation.MasterScreens.AllApplications.route)
            },
            colors = ButtonDefaults.buttonColors(backgroundColor = Color.White)
        ) {
            Text(
                text = "Перейти к чату", style = TextStyle(
                    color = Color.Black,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}*/
