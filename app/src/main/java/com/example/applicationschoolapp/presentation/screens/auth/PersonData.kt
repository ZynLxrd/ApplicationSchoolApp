package com.example.applicationschoolapp.presentation.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.data.api.model.Post
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.screens.PersonalInfoPhoto
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.func.getUsers
import com.example.applicationschoolapp.utils.func.hashPassword
import com.example.applicationschoolapp.utils.func.login

@Composable
fun PersonData(
    viewModel: MainViewModel,
    navController: NavHostController,
    userLogin: String,
    userPassword: String
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(MenuBGColor)
            .padding(all = 16.dp)
    ) {
        PersonDataFields(navController, viewModel, userLogin, userPassword)
    }
}

@Composable
fun PersonDataFields(
    navController: NavController,
    viewModel: MainViewModel,
    userLogin: String,
    userPassword: String
) {
    var name by rememberSaveable { mutableStateOf("") }
    var surname by rememberSaveable { mutableStateOf("") }
    var lastname by rememberSaveable { mutableStateOf("") }
    var phoneNumber by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        PersonalInfoPhoto()
        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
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
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Имя") },
            maxLines = 1,
            singleLine = true,
            isError = name.isEmpty() || name == "A"
        )
        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = surname,
            onValueChange = {
                surname = it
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
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Фамилия") },
            maxLines = 1,
            singleLine = true,
            isError = surname.isEmpty() || surname == "B"
        )
        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = lastname,
            onValueChange = {
                lastname = it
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
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "Отчество") },
            maxLines = 1,
            singleLine = true,
            isError = lastname == "C"
        )
        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = {
                phoneNumber = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .background(Color.White, RoundedCornerShape(20)),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            ),
            shape = RoundedCornerShape(20),
            placeholder = { Text(text = "+7(999)999-99-99") },
            maxLines = 1,
            singleLine = true,
            isError = phoneNumber.isEmpty()
        )
        Spacer(modifier = Modifier.height(30.dp))

        Button(
            modifier = Modifier
                .width(280.dp)
                .clip(RoundedCornerShape(13.dp))
                .border(1.dp, SelectedItemColor, RoundedCornerShape(13.dp)),
            onClick = {
                val user = User(
                    userLogin = userLogin.trim().lowercase(),
                    userPassword = hashPassword(userPassword),
                    userName = name,
                    userSurname = surname,
                    userLastname = lastname,
                    userPhoneNumber = phoneNumber,
                    userPhoto = ""
                )
                viewModel.postUser(user)
                login(user)
                navController.navigate(AppNavigation.NoRoleScreens.NoRoleProfile.route)
            },
            colors = ButtonDefaults.buttonColors(backgroundColor = SelectedItemColor)
        ) {
            Text(
                text = "Продолжить", style = TextStyle(
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}
