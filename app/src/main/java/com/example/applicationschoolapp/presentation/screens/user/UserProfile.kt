package com.example.applicationschoolapp.presentation.screens.user

import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person3
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.nav.graph.BottomBarUser
import com.example.applicationschoolapp.presentation.screens.admin.ProfileEcommerceAdmin
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.AlphaColorBG
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.MyTopAppBar
import com.example.applicationschoolapp.utils.func.getUserByID
import com.example.applicationschoolapp.utils.func.getUsers
import com.example.applicationschoolapp.utils.func.logout
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UserProfileScreen(viewModel: MainViewModel, navHostController: NavHostController) {
    val userId = getUsers()?.idUser
    val activity = (LocalContext.current as? Activity)
    Scaffold(
        bottomBar = { BottomBarUser(navController = navHostController)},
        topBar = { MyTopAppBar {
            logout()
            activity?.finish()
        }}
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MenuBGColor),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileEcommerceEmployee(
                navController = navHostController,
                userId = userId,
                viewModel = viewModel
            )
        }
    }
}

private val optionsListEmployee: ArrayList<OptionsDataEmployee> = ArrayList()


@Composable
fun ProfileEcommerceEmployee(
    navController: NavController,
    userId: Int?,
    viewModel: MainViewModel
) {
    // This indicates if the optionsList has data or not
    // Initially, the list is empty. So, its value is false.
    var listPrepared by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(Unit) {
        withContext(Dispatchers.Default) {
            optionsListEmployee.clear()
            // Add the data to optionsList
            prepareOptionsDataEmployee(userId)
            listPrepared = true
        }
    }
    if (listPrepared) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            item {
                AvatarEmployeeProfile()
            }
            item {
                InfoAboutEmployee(userId, viewModel)
            }
            item {
                Spacer(Modifier.height(30.dp))
            }
            item {
                WelcomeTextEmployeeProfile(viewModel, userId)
            }
            item {
                Spacer(Modifier.height(10.dp))
            }
            items(optionsListEmployee) { item ->
                OptionsItemStyleEmployee(item = item, navController = navController)
            }
            item {
                Divider(color = SelectedItemColor, thickness = 2.dp)
            }
            item {
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}


@Composable
private fun OptionsItemStyleEmployee(
    item: OptionsDataEmployee,
    navController: NavController
) {
    Divider(color = SelectedItemColor, thickness = 2.dp)
    Spacer(modifier = Modifier.height(5.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = true) {
                navController.navigate(route = item.route)
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier
                .size(32.dp),
            imageVector = (item.icon),
            contentDescription = item.title,
            tint = Color.White
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(weight = 3f, fill = false),
                horizontalAlignment = Alignment.CenterHorizontally
                //.padding(start = 16.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    androidx.compose.material.Text(
                        text = item.title,
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontFamily = FontFamily.Default,
                            color = Color.White
                        )
                    )
                }
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    androidx.compose.material.Text(
                        text = item.subTitle,
                        style = TextStyle(
                            fontSize = 14.sp,
                            letterSpacing = (0.8).sp,
                            fontFamily = FontFamily.Default,
                            color = Color.White
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Icon(
                modifier = Modifier
                    .weight(weight = 1f, fill = false),
                imageVector = Icons.Outlined.KeyboardArrowRight,
                contentDescription = item.title,
                tint = SelectedItemColor
            )
        }
    }
    Spacer(modifier = Modifier.height(5.dp))
}

private fun prepareOptionsDataEmployee(userId: Int?) {


    optionsListEmployee.add(
        OptionsDataEmployee(
            icon = Icons.Filled.PersonOutline,
            route = AppNavigation.SettingsScreens.LoginPasswordChange.route,
            title = "Аккаунт",
            subTitle = "Смена логина, пароля..."
        )
    )
    optionsListEmployee.add(
        OptionsDataEmployee(
            icon = Icons.Filled.Settings,
            route = "",
            title = "Настройки",
            subTitle = "Смена темы, уведомления..."
        )
    )
    optionsListEmployee.add(
        OptionsDataEmployee(
            icon = Icons.Filled.Notifications,
            route = "",
            title = "Уведомления",
            subTitle = "Настройки уведомлений"
        )
    )
    optionsListEmployee.add(
        OptionsDataEmployee(
            icon = Icons.Filled.Person3,
            route = "persondata/$userId",
            title = "Личные данные",
            subTitle = "Заполнение личных данных"
        )
    )

}

data class OptionsDataEmployee(
    val icon: ImageVector,
    val title: String,
    val subTitle: String,
    val route: String,
)


@Composable
fun WelcomeTextEmployeeProfile(viewModel: MainViewModel, userId: Int?) {
    val user = getUserByID(userId, viewModel)
    Column {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            androidx.compose.material.Text(
                text = "Добро пожаловать,", style = TextStyle(
                    color = Color.White,
                    fontSize = 18.sp
                )
            )
        }
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            androidx.compose.material.Text(
                text = "${user.userSurname} ${user.userName} ${user.userLastname}",
                style = TextStyle(
                    color = Color.White,
                    fontSize = 18.sp
                )
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}


@Composable
fun InfoAboutEmployee(userId: Int?, viewModel: MainViewModel) {
    val posts = viewModel.allPostResponse.value?.data
    val roles = viewModel.allRoleResponse.value?.data
    val roleId = posts?.firstOrNull { it.userId == userId }?.roleId ?: 7
    val userRole = roles?.firstOrNull { it.idRole == roleId }?.roleName
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(AlphaColorBG)
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceAround,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            androidx.compose.material.Text(
                text = "Роль", style = TextStyle(
                    color = Color.White
                )
            )
            androidx.compose.material.Text(
                text = userRole!!, style = TextStyle(
                    color = SelectedItemColor
                )
            )
        }
    }
}


@Composable
fun AvatarEmployeeProfile() {
    Box(modifier = Modifier.fillMaxWidth()) {
        Image(
            painter = painterResource(id = R.drawable.unavatar),
            contentDescription = "Background Image",
            alpha = 0.4f,
            modifier = Modifier
                .align(Alignment.Center)
                .size(312.dp)
                .clip(RoundedCornerShape(10))
        )
        Image(
            painter = painterResource(id = R.drawable.unavatar),
            contentDescription = "Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .border(2.dp, SelectedItemColor, CircleShape)
                .align(Alignment.Center)
                .alpha(0.6f)
        )
    }
}