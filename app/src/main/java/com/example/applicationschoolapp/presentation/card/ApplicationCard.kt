package com.example.applicationschoolapp.presentation.card

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.data.api.model.Application
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.ui.theme.TopBarBGColor



@Composable
fun ApplicationCard(navController: NavController,
                    application: Application) {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(TopBarBGColor)
            .padding(all = 16.dp)
            .clickable {
                navController.navigate(AppNavigation.LeaderScreens.DistributeApplication.passId(application.idApplication))
            }
    ) {
        val (
            image, text, icon
        ) = createRefs()
        Text(
            modifier = Modifier
                .constrainAs(text) {
                    start.linkTo(image.end)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                }
                .padding(horizontal = 16.dp),
            text = application.applicationDescription,
            color = Color.White,
            fontSize = 22.sp
        )
        Icon(
            modifier = Modifier.constrainAs(icon) {
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
                start.linkTo(parent.end)
            },
            imageVector = Icons.Outlined.KeyboardArrowRight,
            contentDescription = null,
            tint = SelectedItemColor
        )

    }
}