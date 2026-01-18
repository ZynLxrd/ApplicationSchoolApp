
package com.example.applicationschoolapp.presentation.screens.master

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.presentation.navigation.BottomBarScreen
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.DarkPurple
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.ui.theme.TopBarBGColor

@Composable
fun AllApplications(viewModel: MainViewModel, navController: NavHostController) {
    Column(
        Modifier
            .fillMaxSize()
            .background(MenuBGColor)
    ) {
        TopAllApplicationsBar()
        Spacer(modifier = Modifier.height(40.dp))
        ListsWithApplications(navController)
    }
}


@Composable
fun TopAllApplicationsBar() {
    Box(
        modifier = Modifier
            .height(56.dp)
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    topStart = 0.dp,
                    topEnd = 0.dp,
                    bottomStart = 16.dp,
                    bottomEnd = 16.dp
                )
            )
            .background(TopBarBGColor),
    ) {
        Spacer(
            modifier = Modifier
                .width(16.dp)
                .align(Alignment.CenterStart)
        )
        Image(
            painter = painterResource(R.drawable.unavatar),
            contentDescription = "Avatar",
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .align(Alignment.CenterStart)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Text(
                text = "Привет, Евгений",
                fontSize = 14.sp,
                color = Color.White
            )
            Text(
                text = "Желаю удачи",
                fontSize = 14.sp,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.width(140.dp))
        Icon(
            painterResource(id = R.drawable.search),
            contentDescription = null,
            modifier = Modifier.size(30.dp),
            tint = SelectedItemColor
        )
    }
}

@Composable
fun ListsWithApplications(navController: NavController) {
    var expanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf(0) }
    val options = listOf("Option 1", "Option 2", "Option 3")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Box(
            modifier = Modifier
                .width(300.dp)
                .clickable(onClick = { expanded = true })
                .background(DarkPurple, shape = RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {

            Text(text = "Выполненные Заявки", color = Color.White)
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Color.White)
            ) {
                options.forEachIndexed { index, option ->
                    DropdownMenuItem(
                        onClick = {
                            selectedOption = index
                            expanded = false
                            navController.navigate(AppNavigation.MasterScreens.ApplicationInfo.route)
                        }, modifier = Modifier
                            .background(DarkPurple)
                            .width(300.dp)
                    ) {
                        Text(text = option)
                    }
                }
            }
            Icon(
                painterResource(id = R.drawable.dropdownarrow),
                contentDescription = "Forward Arrow",
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(15.dp)
            )
        }
    }
    Spacer(modifier = Modifier.height(40.dp))
    var expanded2 by remember { mutableStateOf(false) }
    var selectedOption2 by remember { mutableStateOf(0) }
    val options2 = listOf("Option 1", "Option 2", "Option 3")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Box(
            modifier = Modifier
                .width(300.dp)
                .clickable(onClick = { expanded2 = true })
                .background(DarkPurple, shape = RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {

            Text(text = "Сегодняшние Заявки", color = Color.White)
            DropdownMenu(
                expanded = expanded2,
                onDismissRequest = { expanded2 = false },
                modifier = Modifier.background(Color.White)
            ) {
                options2.forEachIndexed { index, option2 ->
                    DropdownMenuItem(
                        onClick = {
                            selectedOption2 = index
                            expanded2 = false
                            navController.navigate(BottomBarScreen.ApplicationInfo.route)
                        }, modifier = Modifier
                            .background(DarkPurple)
                            .width(300.dp)
                    ) {
                        Text(text = option2)
                    }
                }
            }
            Icon(
                painterResource(id = R.drawable.dropdownarrow),
                contentDescription = "Forward Arrow",
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(15.dp)
            )
        }
    }
    Spacer(modifier = Modifier.height(40.dp))
    var expanded3 by remember { mutableStateOf(false) }
    var selectedOption3 by remember { mutableStateOf(0) }
    val options3 = listOf("Option 1", "Option 2", "Option 3")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Box(
            modifier = Modifier
                .width(300.dp)
                .clickable(onClick = { expanded3 = true })
                .background(DarkPurple, shape = RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {

            Text(text = "Все Заявки", color = Color.White)
            DropdownMenu(
                expanded = expanded3,
                onDismissRequest = { expanded3 = false },
                modifier = Modifier.background(Color.White)
            ) {
                options3.forEachIndexed { index, option3 ->
                    DropdownMenuItem(
                        onClick = {
                            selectedOption3 = index
                            expanded3 = false
                            navController.navigate(BottomBarScreen.ApplicationInfo.route)
                        }, modifier = Modifier
                            .background(DarkPurple)
                            .width(300.dp)
                    ) {
                        Text(text = option3)
                    }
                }
            }
            Icon(
                painterResource(id = R.drawable.dropdownarrow),
                contentDescription = "Forward Arrow",
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(15.dp)
            )
        }
    }
}
@Preview
@Composable
fun TopAppBarConstraint() {
    ConstraintLayout(
        modifier = Modifier
            .height(56.dp)
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    topStart = 0.dp,
                    topEnd = 0.dp,
                    bottomStart = 16.dp,
                    bottomEnd = 16.dp
                )
            )
            .background(TopBarBGColor),
    ) {
        val (image) = createRefs()
        Image(
            painter = painterResource(R.drawable.unavatar),
            contentDescription = "Avatar",
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .constrainAs(image) {
                    start.linkTo(parent.start)
                }
        )
    }
}