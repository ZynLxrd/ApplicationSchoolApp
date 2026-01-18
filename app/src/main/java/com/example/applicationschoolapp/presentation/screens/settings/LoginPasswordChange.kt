package com.example.applicationschoolapp.presentation.screens.settings

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.func.getUsers
import com.example.applicationschoolapp.utils.func.hashPassword

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun LoginPasswordChangeScreen(navHostController: NavHostController, viewModel: MainViewModel) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = MenuBGColor
    ) {
        val user = getUsers()
        ChangeCredentialsScreen(
            user = user,
            viewModel
        )
    }

}

@Composable
fun ChangeCredentialsScreen(
    user: User?,
    viewModel: MainViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Старый логин: ${user?.userLogin}",
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = SelectedItemColor
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        var newUsername by remember { mutableStateOf("") }
        var newPassword by remember { mutableStateOf("") }
        var oldPassword by remember { mutableStateOf("") }
        var errorState by remember { mutableStateOf(false) }
        TextField(
            value = newUsername,
            onValueChange = { newUsername = it },
            label = { Text("Новый логин") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = oldPassword,
            onValueChange = { oldPassword = it },
            label = { Text("Текущий пароль") },
            modifier = Modifier.fillMaxWidth()
        )
        if (errorState) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Пароль неверен!", style = TextStyle(
                    color = Color.Red,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraLight
                ),
                modifier = Modifier.padding(start = 20.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = newPassword,
            onValueChange = { newPassword = it },
            label = { Text("Новый пароль") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (hashPassword(oldPassword) == user?.userPassword) {
                    val newUser = User(
                        userLogin = newUsername,
                        userPassword = newPassword,
                        userName = user.userName,
                        userSurname = user.userSurname,
                        userLastname = user.userLastname,
                        userPhoto = user.userPhoto,
                        userPhoneNumber = user.userPhoneNumber
                    )
                    viewModel.putUser(user.idUser.toString(), newUser)
                } else errorState = true
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = SelectedItemColor,
                contentColor = Color.White
            ),
        ) {
            Text(text = "Сменить")
        }
    }
}

