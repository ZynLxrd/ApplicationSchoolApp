package com.example.applicationschoolapp.presentation.screens.admin

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.data.api.model.Post
import com.example.applicationschoolapp.nav.graph.BottomBarAdmin
import com.example.applicationschoolapp.presentation.screens.Avatar
import com.example.applicationschoolapp.presentation.screens.InfoAboutUser
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.func.getUserByID
import com.example.applicationschoolapp.utils.func.isPostExists

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UserInfo(navHostController: NavHostController, viewModel: MainViewModel, userId: Int?) {
    Scaffold(
        bottomBar = { BottomBarAdmin(navController = navHostController) }
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .background(MenuBGColor)
        ) {
            Avatar()
            Spacer(Modifier.height(10.dp))
            InfoAboutUser(userId, viewModel)
            Spacer(Modifier.height(20.dp))
            FIOTextUserInfo(userId = userId, viewModel = viewModel)
            Spacer(Modifier.height(30.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                RoleDropdown(viewModel = viewModel, userId)
            }
        }
    }
}

@Composable
fun FIOTextUserInfo(userId: Int?, viewModel: MainViewModel) {
    val user = getUserByID(userId, viewModel)
    Row(
        Modifier
            .fillMaxWidth()
            .background(MenuBGColor)
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = user.userSurname.toString(), style = TextStyle(
                color = SelectedItemColor,
                fontSize = 20.sp
            )
        )
        Text(
            text = user.userName.toString(), style = TextStyle(
                color = SelectedItemColor,
                fontSize = 20.sp
            )
        )
        Text(
            text = user.userLastname.toString(), style = TextStyle(
                color = SelectedItemColor,
                fontSize = 20.sp
            )
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoleDropdown(viewModel: MainViewModel, userId: Int?) {
    val roles = viewModel.allRoleResponse.value?.data

    var errorState by rememberSaveable {
        mutableStateOf(false)
    }
    var errorMessage by rememberSaveable {
        mutableStateOf("")
    }
    var expanded by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf("") }

    val icon = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown
    val buttonText = if (selectedItem == "") "Задать роль" else selectedItem

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedButton(
            onClick = { expanded = !expanded },
            colors = ButtonDefaults.buttonColors(
                containerColor = SelectedItemColor,
                contentColor = Color.White
            )
        ) {
            Text(
                text = buttonText, style = TextStyle(
                    fontSize = 19.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
            Icon(imageVector = icon, contentDescription = null, tint = Color.White)
        }

        Box(modifier = Modifier.align(Alignment.CenterHorizontally)) {
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                roles?.forEach { role ->
                    DropdownMenuItem(
                        text = {
                            Text(text = role.roleName)
                        },
                        onClick = {
                            selectedItem = role.roleName
                            expanded = false
                        },
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedButton(
            onClick = {
                val roleID =
                    viewModel.allRoleResponse.value?.data?.firstOrNull { it.roleName == selectedItem }?.idRole
                val postID =
                    viewModel.allPostResponse.value?.data?.firstOrNull { it.userId == userId }?.idPost
                if (selectedItem != "") {
                    if (isPostExists(viewModel, userId)) {
                        viewModel.putPost(
                            id = postID.toString(),
                            post = Post(
                                userId = userId,
                                roleId = roleID
                            )
                        )
                    } else {
                        viewModel.postPost(
                            Post(
                                userId = userId,
                                roleId = roleID
                            )
                        )
                    }
                } else {
                    errorState = true
                    errorMessage = "Для начала нужно выбрать роль"
                }
            }
        ) { Text(text = "Выдать роль") }

        if (errorState) {
            Text(
                text = errorMessage, style = TextStyle(
                    color = Color.Red,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Light
                )
            )
        }
    }
}
