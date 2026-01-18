package com.example.applicationschoolapp.presentation.screens.auth

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.navigation.BottomBarScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.func.getUsers
import com.example.applicationschoolapp.utils.func.isLogin
import com.example.applicationschoolapp.utils.func.isUserFullLogin

@Composable
fun OpeningScreen(viewModel: MainViewModel, navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MenuBGColor)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LogoLayer()
        MainTextLayer()
        Spacer(modifier = Modifier.height(30.dp))
        SecondTextLayer()
        Spacer(modifier = Modifier.height(30.dp))
        LoginButton(navController)
        Spacer(modifier = Modifier.height(20.dp))
        CreateAccountButton(navController)
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun LogoLayer() {
    Image(
        painter = painterResource(id = R.drawable.logoseven), contentDescription = "Logo",
        contentScale = ContentScale.Crop, modifier = Modifier
            .size(256.dp)
            .clip(CircleShape)
            .border(2.dp, SelectedItemColor, CircleShape)
    )
}

@Composable
fun MainTextLayer() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Добро пожаловать в 777", style = TextStyle(
                color = SelectedItemColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        )
    }
}

@Composable
fun SecondTextLayer() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Теперь все проблемы будут", style = TextStyle(
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "решаться в одном месте!", style = TextStyle(
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}

@Composable
fun LoginButton(navController: NavController) {
    Button(
        modifier = Modifier
            .width(280.dp)
            .clip(RoundedCornerShape(13.dp)),
        onClick = {
            navController.navigate(AppNavigation.Auth.Login.route)
        }, colors = ButtonDefaults.buttonColors(backgroundColor = SelectedItemColor)
    ) {
        Text(
            text = "Войти", style = TextStyle(
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}

@Composable
fun CreateAccountButton(navController: NavController) {
    Button(
        modifier = Modifier
            .width(280.dp)
            .clip(RoundedCornerShape(13.dp))
            .border(1.dp, SelectedItemColor, RoundedCornerShape(13.dp)),
        onClick = {
            navController.navigate(AppNavigation.Auth.SignUp.route)
        }, colors = ButtonDefaults.buttonColors(backgroundColor = Color.White)
    ) {
        Text(
            text = "Создать аккаунт", style = TextStyle(
                color = Color.Black,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}


@Composable
fun TestButtons(navController: NavController) {
    Button(onClick = {
        navController.navigate(AppNavigation.AdminScreens.route)
    }) {
        Text(text = "Админ")
    }
    Button(onClick = {
        navController.navigate(AppNavigation.MasterScreens.route)
    }) {
        Text(text = "Мастер")
    }
    Button(onClick = {
        navController.navigate(AppNavigation.UserScreens.route)
    }) {
        Text(text = "Пользователь")
    }
    Button(onClick = {
        navController.navigate(AppNavigation.NoRoleScreens.route)
    }) {
        Text(text = "Без роли")
    }
}