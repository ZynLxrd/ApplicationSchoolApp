package com.example.applicationschoolapp.presentation.screens.user

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.navigation.NavHostController
import coil.annotation.ExperimentalCoilApi
import coil.compose.rememberImagePainter
import com.example.applicationschoolapp.data.api.model.Application
import com.example.applicationschoolapp.data.api.model.Message
import com.example.applicationschoolapp.data.api.model.Photo
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.nav.graph.BottomBarUser
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import com.example.applicationschoolapp.ui.theme.MenuBGColor
import com.example.applicationschoolapp.ui.theme.SelectedItemColor
import com.example.applicationschoolapp.utils.createImageFile
import com.example.applicationschoolapp.utils.func.getLeadersByDepartment
import com.example.applicationschoolapp.utils.func.getUsers
import java.io.File
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.TimeZone


@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun SendApplication(viewModel: MainViewModel, navController: NavHostController) {
    Scaffold(
        bottomBar = { BottomBarUser(navController = navController) }
    ) {
        SubmitRequestScreen(viewModel)
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterialApi::class, ExperimentalCoilApi::class)
@Composable
fun SubmitRequestScreen(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MenuBGColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        var cabinet by remember {
            mutableStateOf("")
        }
        OutlinedTextField(
            shape = RoundedCornerShape(50),
            value = cabinet,
            onValueChange = {
                cabinet = it
            },
            label = { Text("Кабинет") },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.textFieldColors(
                textColor = SelectedItemColor,
                placeholderColor = Color.Gray,
                focusedIndicatorColor = SelectedItemColor,
                focusedLabelColor = SelectedItemColor,
                cursorColor = SelectedItemColor, unfocusedLabelColor = SelectedItemColor
            ),
        )
        Spacer(modifier = Modifier.height(16.dp))


        var expandedAddress by remember { mutableStateOf(false) }
        val addresses = viewModel.allAddressResponse.value?.data
        var selectedOptionText by remember { mutableStateOf("Выбрать адрес") }


        ExposedDropdownMenuBox(
            expanded = expandedAddress, onExpandedChange = {
                expandedAddress = !expandedAddress
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                value = selectedOptionText,
                onValueChange = {},
                readOnly = true,
                label = { Text("Адрес") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedAddress)
                },
                colors = ExposedDropdownMenuDefaults.textFieldColors(
                    textColor = SelectedItemColor,
                    cursorColor = SelectedItemColor,
                    trailingIconColor = SelectedItemColor,
                    placeholderColor = SelectedItemColor,
                    focusedLabelColor = SelectedItemColor,
                    unfocusedLabelColor = SelectedItemColor
                ),
            )
            ExposedDropdownMenu(
                expanded = expandedAddress,
                onDismissRequest = { expandedAddress = false }) {
                addresses?.forEach { address ->
                    androidx.compose.material3.DropdownMenuItem(
                        text = { Text(address.addressName) },
                        onClick = {
                            selectedOptionText = address.addressName
                            expandedAddress = false
                        },
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        var expandedDepartment by remember { mutableStateOf(false) }
        val departments = viewModel.allDepartmentResponse.value?.data
        var selectedOptionText2 by remember { mutableStateOf("Выбрать отдел") }


        ExposedDropdownMenuBox(
            expanded = expandedDepartment,
            onExpandedChange = {
                expandedDepartment = !expandedDepartment
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                value = selectedOptionText2,
                onValueChange = {},
                readOnly = true,
                label = { Text("Отдел") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedDepartment)
                },
                colors = ExposedDropdownMenuDefaults.textFieldColors(
                    textColor = SelectedItemColor,
                    cursorColor = SelectedItemColor,
                    trailingIconColor = SelectedItemColor,
                    placeholderColor = SelectedItemColor,
                    focusedLabelColor = SelectedItemColor,
                    unfocusedLabelColor = SelectedItemColor
                ),
            )
            ExposedDropdownMenu(
                expanded = expandedDepartment,
                onDismissRequest = { expandedDepartment = false }) {
                departments?.forEach { department ->
                    androidx.compose.material3.DropdownMenuItem(
                        text = { Text(department.departmentName) },
                        onClick = {
                            selectedOptionText2 = department.departmentName
                            expandedDepartment = false
                        },
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))


        var expandedRecipient by remember { mutableStateOf(false) }
        var recipients = listOf<User>()
        if (selectedOptionText2 != "Выбрать отдел") {
             recipients = getLeadersByDepartment(selectedOptionText2, viewModel, "Руководитель")
        }
        else {
            Text(text = "Выбрать отдел сначала надо")
        }
        Log.d("azaza", recipients.toString())
        var selectedOptionText3 by remember { mutableStateOf("Выбрать получателя") }


        ExposedDropdownMenuBox(
            expanded = expandedRecipient,
            onExpandedChange = {
                expandedRecipient = !expandedRecipient
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                value = selectedOptionText3,
                onValueChange = {},
                readOnly = true,
                label = { Text("Получатель") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedRecipient)
                },
                colors = ExposedDropdownMenuDefaults.textFieldColors(
                    textColor = SelectedItemColor,
                    cursorColor = SelectedItemColor,
                    trailingIconColor = SelectedItemColor,
                    placeholderColor = SelectedItemColor,
                    focusedLabelColor = SelectedItemColor,
                    unfocusedLabelColor = SelectedItemColor
                ),
            )
            ExposedDropdownMenu(
                expanded = expandedRecipient,
                onDismissRequest = { expandedRecipient = false }) {
                recipients?.forEach { recipient ->
                    androidx.compose.material3.DropdownMenuItem(
                        text = { Text(recipient.userSurname.toString() + " " + recipient.userName) },
                        onClick = {
                            selectedOptionText3 =
                                recipient.userSurname.toString() + " " + recipient.userName
                            expandedRecipient = false
                        },
                    )
                }
            }
        }



        Spacer(modifier = Modifier.height(16.dp))
        var description by remember { mutableStateOf("") }
        OutlinedTextField(
            shape = RoundedCornerShape(50),
            value = description,
            onValueChange = { description = it },
            label = { Text("Описание заявки") },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.textFieldColors(
                textColor = SelectedItemColor,
                placeholderColor = Color.Gray,
                focusedIndicatorColor = SelectedItemColor,
                focusedLabelColor = SelectedItemColor,
                cursorColor = SelectedItemColor, unfocusedLabelColor = SelectedItemColor
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        val context = LocalContext.current
        val file = context.createImageFile()
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            file
        )

        var capturedImageUri by remember {
            mutableStateOf<Uri>(Uri.EMPTY)
        }

        val cameraLauncher =
            rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) {
                capturedImageUri = uri
            }

        val permissionLauncher = rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) {
            if (it) {
                Toast.makeText(context, "Permission Granted", Toast.LENGTH_SHORT).show()
                cameraLauncher.launch(uri)
            } else {
                Toast.makeText(context, "Permission Denied", Toast.LENGTH_SHORT).show()
            }
        }


        OutlinedButton(
            onClick = {
                val permissionCheckResult =
                    ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                if (permissionCheckResult == PackageManager.PERMISSION_GRANTED) {
                    cameraLauncher.launch(uri)
                } else {
                    // Request a permission
                    permissionLauncher.launch(Manifest.permission.CAMERA)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.Black,
                backgroundColor = Color.White
            ),
            shape = RoundedCornerShape(50)
        ) {
            Text(text = "Прикрепить фотографию")
        }
        Spacer(modifier = Modifier.height(16.dp))
        if (capturedImageUri.path?.isNotEmpty() == true) {
            Box(
                Modifier.size(50.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(8.dp))
                        .scale(0.9f),
                    painter = rememberImagePainter(capturedImageUri),
                    contentDescription = null,
                    contentScale = ContentScale.Fit
                )
            }
        }
        val departmentId =
            departments?.firstOrNull { it.departmentName == selectedOptionText2 }?.idDepartment
        val addressId = addresses?.firstOrNull { it.addressName == selectedOptionText }?.idAddress
        val userId =
            recipients?.firstOrNull { it.userSurname + " " + it.userName == selectedOptionText3 }?.idUser

        val sdf = SimpleDateFormat("yyyyMMdd_HHmmss")
        sdf.timeZone = TimeZone.getTimeZone("Europe/Moscow")
        val currentDateAndTime = sdf.format(Date())

        val newSdf = SimpleDateFormat("dd-MM-yyyy")
        val formattedDate = newSdf.format(sdf.parse(currentDateAndTime))


        OutlinedButton(
            onClick = {

                viewModel.postApplication(
                    Application(
                        cabinet = cabinet,
                        departmentId = departmentId,
                        addressId = addressId,
                        applicationDescription = description,
                        userId = userId
                    )
                )

               /* val message = Message(
                    messageText = "Отправлена заявка $formattedDate",
                    userId = getUsers()?.idUser,
                    sendDate = formattedDate,
                )
                viewModel.postMessage(message)
                viewModel.postPhoto(
                    Photo(
                        typePhoto = "Из галереи",
                        messageId = message.idMessage,
                        photoLink = capturedImageUri.path,
                    ),
                )*/
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.Black,
                backgroundColor = Color.White
            ),
            shape = RoundedCornerShape(50)
        ) {
            Text(text = "Отправить заявку")
        }
    }
}


fun Context.createImageFile(): File {
    // Create an image file name
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
    val imageFileName = "JPEG_" + timeStamp + "_"
    return File.createTempFile(
        imageFileName, /* prefix */
        ".jpg", /* suffix */
        externalCacheDir      /* directory */
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun rememberTimestamp(): String {
    val currentTimestamp = remember { mutableStateOf("") }

    // Update the current timestamp whenever the composable recomposes
    currentTimestamp.value = LocalDateTime.ofInstant(Instant.now(), ZoneOffset.UTC)
        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))

    return currentTimestamp.value
}





