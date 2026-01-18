package com.example.applicationschoolapp.presentation.screens.master

import android.annotation.SuppressLint
import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.applicationschoolapp.data.api.model.Application
import com.example.applicationschoolapp.nav.AppNavigation
import com.example.applicationschoolapp.nav.graph.BottomBarMaster
import com.example.applicationschoolapp.presentation.card.ApplicationCard
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.*
import com.example.applicationschoolapp.utils.func.getOnlyAwaitApplicationHistories
import com.example.applicationschoolapp.utils.func.getOnlyAwaitApplications
import com.example.applicationschoolapp.utils.func.getOnlyCompletedApplicationHistories
import com.example.applicationschoolapp.utils.func.getOnlyCompletedApplications
import com.example.applicationschoolapp.utils.func.getOnlyMyApplications
import com.example.applicationschoolapp.utils.func.getOnlyMyApplicationsHistories
import com.example.applicationschoolapp.utils.func.getUsers
import com.example.applicationschoolapp.utils.func.logout
import kotlin.math.PI
import kotlin.math.atan2


const val applicationsToday: Boolean = false

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun AboutApplications(viewModel: MainViewModel, navController: NavHostController) {
    val userId = getUsers()?.idUser
    Scaffold(
        bottomBar = { BottomBarMaster(navController = navController)},
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MenuBGColor)
                .padding(5.dp),
//            .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Ваши заявки",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                color = SelectedItemColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 30.dp)
            )
            Spacer(modifier = Modifier.height(40.dp))
            Box(
                contentAlignment = Alignment.TopCenter
            ) {
                val myApplications = getOnlyMyApplicationsHistories(viewModel, userId)
                if (!applicationsToday) {
                    PieChart(
                        modifier = Modifier
                            .size(100.dp),
                        input = listOf(
                            PieChartInput(
                                color = UnCompletedApplicationsColor,
                                value = getOnlyAwaitApplicationHistories(viewModel, myApplications).count(),
                                description = "В ожидании"
                            ),
                            PieChartInput(
                                color = CompletedApplicationsColor,
                                value = getOnlyCompletedApplicationHistories(viewModel, myApplications).count(),
                                description = "Выполнено"
                            ),
                        ),
                        centerText = myApplications.count().toString()
                    )
                } else {
                    PieChart(
                        modifier = Modifier
                            .size(100.dp),
                        input = listOf(
                            PieChartInput(
                                color = CompletedApplicationsColor,
                                value = 21,
                                description = "Выполнено"
                            ),
                            PieChartInput(
                                color = TodayApplciationsColor,
                                value = 5,
                                description = "Срок выполнения - сегодня"
                            ),
                        ),
                        centerText = "55"
                    )
                }
            }
            Spacer(modifier = Modifier.height(60.dp))
            DetailColorsRow(navController = navController)
        }
    }
}


@Composable
fun PieChart(
    modifier: Modifier = Modifier,
    radius: Float = 250f,
    innerRadius: Float = 125f,
    input: List<PieChartInput>,
    centerText: String = "50"
) {
    var circleCenter by remember {
        mutableStateOf(Offset.Zero)
    }

    var inputList by remember {
        mutableStateOf(input)
    }
    var isCenterTapped by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(true) {
                    detectTapGestures(
                        onTap = { offset ->
                            val tapAngleInDegrees = (-atan2(
                                x = circleCenter.y - offset.y,
                                y = circleCenter.x - offset.x
                            ) * (180f / PI).toFloat() - 90f).mod(360f)
                            val centerClicked = if (tapAngleInDegrees < 90) {
                                offset.x < circleCenter.x + innerRadius && offset.y < circleCenter.y + innerRadius
                            } else if (tapAngleInDegrees < 180) {
                                offset.x > circleCenter.x - innerRadius && offset.y < circleCenter.y + innerRadius
                            } else if (tapAngleInDegrees < 270) {
                                offset.x > circleCenter.x - innerRadius && offset.y > circleCenter.y - innerRadius
                            } else {
                                offset.x < circleCenter.x + innerRadius && offset.y > circleCenter.y - innerRadius
                            }

                            /*if (centerClicked) {
                                inputList = inputList.map {
                                    it.copy(isTapped = !isCenterTapped)
                                }
                                isCenterTapped = !isCenterTapped
                            } else {
                                val anglePerValue = 360f / input.sumOf {
                                    it.value
                                }
                                var currAngle = 0f
                                inputList.forEach { pieChartInput ->

                                    currAngle += pieChartInput.value * anglePerValue
                                    if (tapAngleInDegrees < currAngle) {
                                        val description = pieChartInput.description
                                        inputList = inputList.map {
                                            if (description == it.description) {
                                                it.copy(isTapped = !it.isTapped)
                                            } else {
                                                it.copy(isTapped = false)
                                            }
                                        }
                                        return@detectTapGestures
                                    }
                                }
                            }*/
                        }
                    )
                }
        ) {
            val width = size.width
            val height = size.height
            circleCenter = Offset(x = width / 2f, y = height / 2f)

            val totalValue = input.sumOf {
                it.value
            }
            val anglePerValue = 360f / totalValue
            var currentStartAngle = 0f

            inputList.forEach { pieChartInput ->
                val scale = if (pieChartInput.isTapped) 1.1f else 1.0f
                val angleToDraw = pieChartInput.value * anglePerValue
                scale(scale) {
                    drawArc(
                        color = pieChartInput.color,
                        startAngle = currentStartAngle,
                        sweepAngle = angleToDraw,
                        useCenter = true,
                        size = Size(
                            width = radius * 2f,
                            height = radius * 2f
                        ),
                        topLeft = Offset(
                            (width - radius * 2f) / 2f,
                            (height - radius * 2f) / 2f
                        )
                    )
                    currentStartAngle += angleToDraw
                }
                var rotateAngle = currentStartAngle - angleToDraw / 2f - 90f
                var factor = 1f
                if (rotateAngle > 90f) {
                    rotateAngle = (rotateAngle + 180).mod(360f)
                    factor = -0.92f
                }

                val percentage = (pieChartInput.value / totalValue.toFloat() * 100).toInt()
                val value = pieChartInput.value
                drawContext.canvas.nativeCanvas.apply {
                    if (percentage > 3) {
                        rotate(rotateAngle) {
                            drawText(
                                "$value",
                                circleCenter.x,
                                circleCenter.y + (radius - (radius - innerRadius) / 2f) * factor,
                                Paint().apply {
                                    textSize = 25.sp.toPx()
                                    textAlign = Paint.Align.CENTER
                                    color = Black.copy(alpha = 0.9f).toArgb()
                                }
                            )
                        }
                    }
                }
                if (pieChartInput.isTapped) {
                    val tabRotation = currentStartAngle - angleToDraw - 90f
                    rotate(tabRotation) {
                        drawRoundRect(
                            topLeft = circleCenter,
                            size = Size(8f, radius * 1.1f),
                            color = Purple500,
                            cornerRadius = CornerRadius(15f, 15f)
                        )
                    }
                    rotate(tabRotation + angleToDraw) {
                        drawRoundRect(
                            topLeft = circleCenter,
                            size = Size(8f, radius * 1.1f),
                            color = Purple700,
                            cornerRadius = CornerRadius(15f, 15f)
                        )
                    }
                    rotate(rotateAngle) {
                        drawContext.canvas.nativeCanvas.apply {
                            drawText(
                                "${pieChartInput.description}: ${pieChartInput.value}",
                                circleCenter.x,
                                circleCenter.y + radius * 1.3f * factor,
                                Paint().apply {
                                    textSize = 20.sp.toPx()
                                    textAlign = Paint.Align.CENTER
                                    color = White.toArgb()
                                    isFakeBoldText = true
                                }
                            )
                        }
                    }
                }
            }

            if (inputList.first().isTapped) {
                rotate(-90f) {
                    drawRoundRect(
                        topLeft = circleCenter,
                        size = Size(8f, radius * 1.1f),
                        color = Color.Magenta,
                        cornerRadius = CornerRadius(15f, 15f)
                    )
                }
            }
            drawContext.canvas.nativeCanvas.apply {
                drawCircle(
                    circleCenter.x,
                    circleCenter.y,
                    innerRadius,
                    Paint().apply {
                        color = White.toArgb()
                        setShadowLayer(10f, 0f, 0f, White.toArgb())
                    }
                )
            }
        }
        Text(
            centerText,
            modifier = Modifier
                .width(Dp(innerRadius / 1.5f))
                .padding(25.dp),
            fontWeight = FontWeight.SemiBold,
            fontSize = 28.sp,
            textAlign = TextAlign.Center
        )
    }

}

@Composable
fun DetailColorsRow(navController: NavController) {
    val completed = listOf(UnCompletedApplicationsColor, UnCompletedApplicationsColor)
    val uncompleted = listOf(CompletedApplicationsColor, CompletedApplicationsColor)
    val today = listOf(TodayApplciationsColor, TodayApplciationsColor)
    Column(modifier = Modifier.fillMaxHeight()) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Canvas(modifier = Modifier.size(40.dp)) {
                drawCircle(
                    radius = 25f,
                    brush = Brush.linearGradient(completed),
                )
            }
            Text(modifier = Modifier.clickable {
                navController.navigate(AppNavigation.MasterScreens.CompletedApplications.route)
            }, text = " - Ожидающие принятия заявки", color = White)
        }
       Spacer(Modifier.height(30.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Canvas(modifier = Modifier.size(40.dp)) {
                drawCircle(
                    radius = 25f,
                    brush = Brush.linearGradient(uncompleted),
                )
            }
            Text(modifier = Modifier.clickable {
                navController.navigate(AppNavigation.MasterScreens.AwaitApplications.route)
            }, text = " - Выполненные заявки", color = White)
        }
        /*if (applicationsToday) {
            Spacer(Modifier.height(30.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Canvas(modifier = Modifier.size(40.dp)) {
                    drawCircle(
                        radius = 25f,
                        brush = Brush.linearGradient(today),
                    )
                }
                Text(modifier = Modifier.clickable {
                    navController.navigate(AppNavigation.MasterScreens.TodayApplications.route)
                },text = " - Сегодняшние заявки", color = White)
            }
            Spacer(Modifier.height(50.dp))
        }*/
    }
}

@Composable
fun AboutApplicationsListOfAwait(
    applications: List<Application>,
    navController: NavController
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(text = "Ожидающие выполнения заявки", color = White)
        LazyColumn(contentPadding = PaddingValues(4.dp)) {
            itemsIndexed(applications) {_, application ->
                ApplicationCard(navController = navController, application = application)
            }
        }

    }
}


data class PieChartInput(
    val color: Color,
    val value: Int,
    val description: String,
    val isTapped: Boolean = false
)





