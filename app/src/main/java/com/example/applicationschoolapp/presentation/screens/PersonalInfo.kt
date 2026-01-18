package com.example.applicationschoolapp.presentation.screens

import android.graphics.Paint.Align
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.presentation.navigation.BottomBarScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor


var isedit = false
@Composable
fun PersonalInfo(viewModel: MainViewModel, navController: NavHostController) {
    Column(
        Modifier
            .fillMaxSize()
            .background(MenuBGColor)
            .verticalScroll(rememberScrollState())
    ) {
        PersonalInfoTopAppBar(navController = navController)
        Spacer(Modifier.height(30.dp))
        PersonalInfoPhoto()
        Spacer(Modifier.height(20.dp))
        PersonalInfoFields()
        Spacer(modifier = Modifier.height(40.dp))
        PersonalInfoButtons()
        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
fun PersonalInfoTopAppBar(navController: NavController) {
    TopAppBar(
        title = {
            Text(text = "Личные данные", color = SelectedItemColor)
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

@Composable
fun PersonalInfoPhoto() {
    Box(modifier = Modifier.fillMaxWidth()) {
        Image(
            painter = painterResource(id = R.drawable.unavatar),
            contentDescription = "Background Image",
            alpha = 0.4f,
            modifier = Modifier
                .align(Alignment.Center)
                .size(128.dp)
                .clip(CircleShape)
                .border(2.dp, SelectedItemColor, CircleShape)
        )
        Image(
            painter = painterResource(id = R.drawable.addphoto),
            contentDescription = "Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(32.dp)
                .align(Alignment.Center)
                .clickable {

                }
        )
    }
}

@Composable
fun PersonalInfoFields() {

    var username by remember { mutableStateOf("") }
    var usersurname by remember { mutableStateOf("") }
    var userlastname by remember { mutableStateOf("") }
    var userphone by remember { mutableStateOf("+7(") }
    var userpost by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 20.dp)
    ) {
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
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
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Имя") },
            maxLines = 1,
            singleLine = true
        )
    }
    Spacer(modifier = Modifier.height(10.dp))
    Box(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 20.dp)
    ) {
        OutlinedTextField(
            value = usersurname,
            onValueChange = { usersurname = it },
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
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Фамилия") },
            maxLines = 1,
            singleLine = true
        )
    }
    Spacer(modifier = Modifier.height(10.dp))
    Box(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 20.dp)
    ) {
        OutlinedTextField(
            value = userlastname,
            onValueChange = { userlastname = it },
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
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Отчество") },
            maxLines = 1,
            singleLine = true
        )
    }
    Spacer(modifier = Modifier.height(10.dp))
    Box(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 20.dp)
    ) {
        OutlinedTextField(
            value = userphone,
            onValueChange = { userphone = it },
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
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Номер телефона") },
            maxLines = 1,
            singleLine = true
        )
    }
    Spacer(modifier = Modifier.height(10.dp))
    Box(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 20.dp)
    ) {
        OutlinedTextField(
            value = userpost,
            onValueChange = { userpost = it },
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
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Должность") },
            maxLines = 1,
            singleLine = true
        )
    }
}

@Composable
fun PersonalInfoButtons() {
    if (!isedit) {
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
                    isedit = true
                },
                colors = ButtonDefaults.buttonColors(backgroundColor = SelectedItemColor)
            ) {
                Text(
                    text = "Зарегистрироваться", style = TextStyle(
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        }

    } else {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Отмена",
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.clickable {
                    isedit = false
                })
            Spacer(modifier = Modifier.width(20.dp))
            Button(
                modifier = Modifier
                    .width(200.dp)
                    .clip(RoundedCornerShape(13.dp))
                    .border(1.dp, SelectedItemColor, RoundedCornerShape(13.dp)),
                onClick = {
                    isedit = true
                },
                colors = ButtonDefaults.buttonColors(backgroundColor = SelectedItemColor)
            ) {
                Text(
                    text = "Сохранить изменения", style = TextStyle(
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        }
    }
}