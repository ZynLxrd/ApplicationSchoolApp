package com.example.applicationschoolapp.presentation.screens.admin

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.nav.graph.BottomBarAdmin
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AllUsers(viewModel: MainViewModel, navHostController: NavHostController) {
    Scaffold(
        bottomBar = { BottomBarAdmin(navController = navHostController) }
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .background(MenuBGColor)
        ) {
            val users = viewModel.allUserResponse.value?.data
            SearchWidget(
                query = "",
                onQueryChange = {},
                onSearchAction = { /*TODO*/ },
                modifier = Modifier
                    .fillMaxWidth()
            )
            users?.let { UserList(users = it, navHostController) }
            Spacer(modifier = Modifier.height(250.dp))
        }
    }
}


@Composable
fun SearchWidget(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearchAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxWidth()) {
        TextField(
            value = TextFieldValue(query),
            onValueChange = { onQueryChange(it.text) },
            modifier = Modifier
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Search
            ),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = MenuBGColor,
                focusedContainerColor = MenuBGColor,
                focusedIndicatorColor = SelectedItemColor
            ),
            placeholder = {
                Text(
                    "Поиск", style = TextStyle(
                        color = SelectedItemColor
                    )
                )
            },
            leadingIcon = {
                IconButton(onClick = onSearchAction) {
                    Icon(
                        Icons.Filled.Search,
                        contentDescription = "Search",
                        tint = SelectedItemColor
                    )
                }
            }
        )
    }
}

@Composable
fun UserList(users: List<User>, navController: NavController) {
    LazyColumn(
        Modifier
            .background(MenuBGColor)
    ) {
        items(users) { user ->
            UserCard(user = user, navController)
        }
        item {
            Spacer(modifier = Modifier.height(250.dp))
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserCard(user: User, navController: NavController) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        ElevatedCard(
            onClick = {
                navController.navigate(AppNavigation.AdminScreens.UserInfo.passId(user.idUser))
            },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(75.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MenuBGColor)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.unavatar),
                    contentDescription = null,
                    modifier = Modifier
                        .align(
                            Alignment.CenterStart
                        )
                        .padding(start = 20.dp)
                        .size(48.dp)
                        .clip(CircleShape)
                )
                Text(
                    text = "${user.userSurname} ${user.userName}",
                    modifier = Modifier.align(
                        Alignment.Center
                    ),
                    style = TextStyle(color = Color.Cyan, fontSize = 22.sp)
                )
                Icon(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    imageVector = Icons.Filled.ArrowForwardIos,
                    contentDescription = null,
                    tint = SelectedItemColor
                )
            }
        }
    }
}

@Preview
@Composable
fun CheckTheCard() {
    UserCard(
        user = User(
            userLogin = "mail@mail.ru",
            userPassword = "Qwertty12@",
            userName = "Евгений",
            userSurname = "Бобряшов",
            userLastname = "Викторович"
        ),
        navController = rememberNavController()
    )
}

/*
@Preview
@Composable
fun PreviewAllUsers() {
    AllUsers(navHostController = rememberNavController())
}*/
