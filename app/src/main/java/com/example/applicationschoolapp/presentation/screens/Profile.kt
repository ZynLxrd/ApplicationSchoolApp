package com.example.applicationschoolapp.presentation.screens

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.pm.ApplicationInfo
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.AlphaColorBG
import com.example.applicationschoolapp.ui.theme.ApplicationSchoolAppTheme
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.applicationschoolapp.R.*
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.utils.MyTopAppBar
import com.example.applicationschoolapp.utils.func.getCurrentUserRole
import com.example.applicationschoolapp.utils.func.getUserByID
import com.example.applicationschoolapp.utils.func.getUsers
import com.example.applicationschoolapp.utils.func.logout

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: MainViewModel,
) {
    val activity = (LocalContext.current as? Activity)
    val userId = getUsers()?.idUser
    ApplicationSchoolAppTheme() {
        Scaffold(
            topBar = {
                MyTopAppBar(onExitClick = {
                    logout()
                    activity?.finish()
                })
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MenuBGColor),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ProfileEcommerce(
                    navController = navController,
                    userId = userId,
                    viewModel = viewModel
                )
            }
        }
    }
}


private val optionsList: ArrayList<OptionsData> = ArrayList()


@Composable
fun ProfileEcommerce(
    context: Context = LocalContext.current.applicationContext,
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
            optionsList.clear()
            // Add the data to optionsList
            prepareOptionsData(userId)
            listPrepared = true
        }
    }
    if (listPrepared) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            item {
                Avatar()
            }
            item {
                InfoAboutUser(userId, viewModel)
            }
            item {
                Spacer(Modifier.height(30.dp))
            }
            item {
                WelcomeText(viewModel, userId)
            }
            item {
                Spacer(Modifier.height(10.dp))
            }
            items(optionsList) { item ->
                OptionsItemStyle(item = item, context = context, navController = navController)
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
private fun OptionsItemStyle(
    item: OptionsData,
    context: Context,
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
            painter = painterResource(id = item.icon),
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
                    Text(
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
                    Text(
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

private fun prepareOptionsData(userId: Int?) {

    val appIcons = Icons.Outlined

    optionsList.add(
        OptionsData(
            icon = drawable.persondata,
            route = "",
            title = "Аккаунт",
            subTitle = "Смена пароля, должности..."
        )
    )
    optionsList.add(
        OptionsData(
            icon = drawable.persondata,
            route = "",
            title = "Настройки",
            subTitle = "Смена темы, уведомления..."
        )
    )
    optionsList.add(
        OptionsData(
            icon = drawable.persondata,
            route = "",
            title = "Уведомления",
            subTitle = "Настройки уведомлений"
        )
    )
    optionsList.add(
        OptionsData(
            icon = drawable.persondata,
            route = "persondata/$userId",
            title = "Личные данные",
            subTitle = "Заполнение личных данных"
        )
    )

}

data class OptionsData(
    val icon: Int,
    val title: String,
    val subTitle: String,
    val route: String,
)


@Composable
fun WelcomeText(viewModel: MainViewModel, userId: Int?) {
    val user = getUserByID(userId, viewModel)
    Column {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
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
            Text(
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
fun InfoAboutUser(userId: Int?, viewModel: MainViewModel) {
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
            Text(
                text = "Роль", style = TextStyle(
                    color = Color.White
                )
            )
                Text(
                    text = userRole!!, style = TextStyle(
                        color = SelectedItemColor
                    )
                )
        }
    }
}


@Composable
fun Avatar() {
    Box(modifier = Modifier.fillMaxWidth()) {
        Image(
            painter = painterResource(id = drawable.unavatar),
            contentDescription = "Background Image",
            alpha = 0.4f,
            modifier = Modifier
                .align(Alignment.Center)
                .size(312.dp)
                .clip(RoundedCornerShape(10))
        )
        Image(
            painter = painterResource(id = drawable.unavatar),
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






