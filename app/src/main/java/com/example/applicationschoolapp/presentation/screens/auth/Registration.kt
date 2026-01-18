package com.example.applicationschoolapp.presentation.screens.auth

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
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.utils.func.generatePhoneNumber
import com.example.applicationschoolapp.utils.func.hashPassword

@Composable
fun Registration(
    viewModel: MainViewModel,
    navController: NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MenuBGColor)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LogoLayerReg()
        Spacer(modifier = Modifier.height(20.dp))
        MainTextReg()
        Spacer(modifier = Modifier.height(10.dp))
        RegFieldsLayer(navController, viewModel)
        Spacer(modifier = Modifier.height(30.dp))
        /*SignUpButton(navController, viewModel)
        Spacer(modifier = Modifier.height(25.dp))*/
        LastRegText(navController)
        Spacer(modifier = Modifier.height(100.dp))
    }
}


@Composable
fun LogoLayerReg() {
    Image(
        painter = painterResource(id = R.drawable.logoseven), contentDescription = "Logo",
        contentScale = ContentScale.Crop, modifier = Modifier
            .size(128.dp)
            .clip(CircleShape)
            .border(2.dp, SelectedItemColor, CircleShape)
    )
}

@Composable
fun MainTextReg() {
    Text(
        text = "Создание аккаунта", style = TextStyle(
            color = SelectedItemColor,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    )
}


@Composable
fun RegFieldsLayer(
    navController: NavController,
    viewModel: MainViewModel
) {

    var userLogin by remember { mutableStateOf("") }
    var userPassword by remember { mutableStateOf("") }
    var isButtonEnabled by remember { mutableStateOf(false) }
    var userRepeatPassword by remember { mutableStateOf("") }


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
                        && userRepeatPassword.isNotEmpty()
                        && userRepeatPassword == userPassword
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
            placeholder = { Text(text = "Почта") },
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
                        && userRepeatPassword.isNotEmpty()
                        && userRepeatPassword == userPassword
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
            placeholder = { Text(text = "Пароль") },
            maxLines = 1,
            singleLine = true
        )
    }


    Box(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 20.dp)
    ) {
        OutlinedTextField(
            value = userRepeatPassword,
            onValueChange = {
                userRepeatPassword = it
                isButtonEnabled =
                    userLogin.isNotEmpty()
                            && userPassword.isNotEmpty()
                            && userRepeatPassword.isNotEmpty()
                            && userRepeatPassword == userPassword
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
            placeholder = { Text(text = "Подтвердите пароль") },
            maxLines = 1,
            singleLine = true
        )
    }
    Spacer(modifier = Modifier.height(30.dp))
    Button(
        modifier = Modifier
            .width(280.dp)
            .clip(RoundedCornerShape(13.dp))
            .border(1.dp, SelectedItemColor, RoundedCornerShape(13.dp)),
        onClick = {
            navController.navigate(AppNavigation.Auth.PersonData.passLoginAndPassword(userLogin, userPassword))
        },
        colors = ButtonDefaults.buttonColors(backgroundColor = SelectedItemColor)
    ) {
        Text(
            text = "Зарегистрироваться", style = TextStyle(
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}

@Composable
fun LastRegText(navController: NavController) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Text(
            text = "Уже есть аккаунт?",
            style = TextStyle(color = Color.White, fontSize = 14.sp)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text = "Войти",
            style = TextStyle(color = SelectedItemColor, fontSize = 14.sp),
            modifier = Modifier.clickable {
                navController.navigate(AppNavigation.Auth.Login.route)
            })
    }
}