package com.example.applicationschoolapp.presentation.screens.auth

import android.util.Log
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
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
import com.example.applicationschoolapp.utils.func.getCurrentUserRole
import com.example.applicationschoolapp.utils.func.hashPassword
import com.example.applicationschoolapp.utils.func.logInUser
import com.example.applicationschoolapp.utils.func.login

@Composable
fun Login(viewModel: MainViewModel, navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MenuBGColor)
    ) {
        TopLoginLayer()
        LoginFields(navController, viewModel)
        Spacer(modifier = Modifier.height(40.dp))
        OrWithLines()
        Spacer(modifier = Modifier.height(20.dp))
       /* GoogleLoginButton()*/
        Spacer(modifier = Modifier.height(40.dp))
        LastTextLogin(navController)
        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
fun TopLoginLayer() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 16.dp)
    ) {
        Text(
            text = "Вход", style = TextStyle(
                color = SelectedItemColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.align(Alignment.BottomStart)
        )
        Image(
            painter = painterResource(id = R.drawable.logoseven), contentDescription = "Logo",
            contentScale = ContentScale.Crop, modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .border(2.dp, SelectedItemColor, CircleShape)
                .align(Alignment.TopEnd)
        )
    }
}

@Composable
fun LoginFields(navController: NavController, viewModel: MainViewModel) {
    var userLogin by remember { mutableStateOf("") }
    var userPassword by remember { mutableStateOf("") }
    var isButtonEnabled by remember { mutableStateOf(false) }

    var passwordVisibility by remember { mutableStateOf(false) }
    val icon = if (passwordVisibility) {
        painterResource(id = R.drawable.design_ic_visibility)
    } else {
        painterResource(id = R.drawable.design_visibility_off)
    }
    Box(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 20.dp)
    ) {
        OutlinedTextField(
            value = userLogin,
            onValueChange = {
                userLogin = it
                userLogin = it
                isButtonEnabled = userLogin.isNotEmpty()
                        && userPassword.isNotEmpty()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .background(Color.White, RoundedCornerShape(20)),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Characters,
                autoCorrect = false,
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.None
            ),
            leadingIcon = {
                IconButton(onClick = { }) {
                    Icon(
                        imageVector = Icons.Filled.Email,
                        contentDescription = "E-mail TF Icon",
                        tint = SelectedItemColor
                    )
                }
            },
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Ваша почта...") },
            maxLines = 1,
            singleLine = true
        )
    }

    Box(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 20.dp)
    ) {
        OutlinedTextField(
            value = userPassword,
            onValueChange = {
                userPassword = it
                isButtonEnabled = userLogin.isNotEmpty()
                        && userPassword.isNotEmpty()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .background(Color.White, RoundedCornerShape(20)),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Characters,
                autoCorrect = false,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.None
            ),
            trailingIcon = {
                IconButton(onClick = {
                    passwordVisibility = !passwordVisibility
                }) {
                    Icon(
                        painter = icon,
                        contentDescription = "Visibility of password",
                        tint = SelectedItemColor
                    )
                }
            },
            visualTransformation = if (passwordVisibility) VisualTransformation.None
            else PasswordVisualTransformation(),
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Пароль...") },
            maxLines = 1,
            singleLine = true
        )
    }

    //RememberUserLayer
    val checkedState = remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checkedState.value,
            onCheckedChange = { checkedState.value = it },
            modifier = Modifier
                .padding(end = 16.dp)
                .size(24.dp)
                .clip(CircleShape),
            colors = CheckboxDefaults.colors(
                checkedColor = SelectedItemColor,
                uncheckedColor = Color.White
            ),
        )
        Text(text = "Запомнить данные", color = Color.White)
    }

    //LogInButtonLayer
    val users = viewModel.allUserResponse.value?.data
    var errorMessage by remember {
        mutableStateOf("")
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            modifier = Modifier
                .width(280.dp)
                .clip(RoundedCornerShape(13.dp))
                .border(1.dp, SelectedItemColor, RoundedCornerShape(13.dp)),
            onClick = {
                val user = users?.firstOrNull { it.userLogin == userLogin.trim().lowercase() }
                if (user != null) {
                    if (user.userPassword == hashPassword(userPassword)) {
                        login(user)
                        when (getCurrentUserRole(viewModel)) {
                            "Администратор" -> {
                                navController.navigate(AppNavigation.AdminScreens.AdminProfile.route)
                            }

                            "Мастер" -> {
                                navController.navigate(AppNavigation.MasterScreens.AboutApplications.route)
                            }

                            "Без роли" -> {
                                navController.navigate(AppNavigation.NoRoleScreens.NoRoleProfile.route)
                            }

                            "Сотрудник" -> {
                                navController.navigate(AppNavigation.UserScreens.UserProfile.route)
                            }

                            "Руководитель" -> {
                                navController.navigate(AppNavigation.LeaderScreens.AllLeaderApplications.route)
                            }
                        }
                    } else {
                        errorMessage = "Неверный пароль"
                        Log.d("errorMessage", errorMessage)
                    }
                } else {
                    errorMessage = "Пользователь с таким логином не найден"
                    Log.d("errorMessage", errorMessage)
                }
            },
            colors = ButtonDefaults.buttonColors(backgroundColor = SelectedItemColor)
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
}

@Composable
fun OrWithLines() {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Spacer(modifier = Modifier.width(16.dp))
        Spacer(
            modifier = Modifier
                .width(110.dp)
                .height(2.dp)
                .background(Color.Gray)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = "Или с помощью", style = TextStyle(
                color = Color.Gray,
                fontSize = 14.sp
            )
        )
        Spacer(modifier = Modifier.width(16.dp))
        Spacer(
            modifier = Modifier
                .width(110.dp)
                .height(2.dp)
                .background(Color.Gray)
        )
        Spacer(modifier = Modifier.width(16.dp))
    }
}

/*@Composable
fun GoogleLoginButton() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            modifier = Modifier
                .width(280.dp)
                .clip(RoundedCornerShape(13.dp))
                .border(1.dp, Color.Gray, RoundedCornerShape(13.dp)),
            onClick = {

            },
            colors = ButtonDefaults.buttonColors(backgroundColor = Color.White)
        ) {
            Image(
                painterResource(id = R.drawable.goo),
                modifier = Modifier.size(25.dp),
                contentDescription = "Google Icon"
            )
            Text(
                text = "Google", style = TextStyle(
                    color = Color.Black,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Light
                )
            )
        }
    }
}*/

@Composable
fun LastTextLogin(navController: NavController) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Text(
            text = "Нет аккаунта?",
            style = TextStyle(color = Color.White, fontSize = 14.sp)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text = "Зарегистрируйтесь",
            style = TextStyle(color = SelectedItemColor, fontSize = 14.sp),
            modifier = Modifier.clickable {
                navController.navigate(AppNavigation.Auth.SignUp.route)
            }
        )
    }
}
