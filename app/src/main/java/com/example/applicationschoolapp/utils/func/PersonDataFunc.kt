package com.example.applicationschoolapp.utils.func

import com.example.applicationschoolapp.data.api.model.Role
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import io.paperdb.Paper
import kotlin.random.Random


fun fullLogin(user: User?) {
    user?.let { Paper.book("PersonData").write("user", it) }
}


fun isFirstLogin(): Boolean {
    Paper.book("PersonData").read<User>("user").let {
        return it == null
    }
}


fun isUserFullLogin(user: User?): Boolean {
    return user?.userName != "A" && user?.userSurname != "B" && user?.userLastname != "C"
}

fun getUserByID(id: Int?, viewModel: MainViewModel): User {
    val users = viewModel.allUserResponse.value?.data
    return users?.firstOrNull { it.idUser == id } ?: User(
        userLogin = "NONE",
        userPassword = "NONE",
        userName = "NONE",
        userSurname = "NONE",
        userLastname = "NONE",
        userPhoneNumber = "NONE",
        userPhoto = "NONE",
    )
}

fun generatePhoneNumber(): String {
    val random = Random.Default
    val regionCode = random.nextInt(100, 1000)
    val firstPart = random.nextInt(100, 1000)
    val secondPart = random.nextInt(10, 100)
    val thirdPart = random.nextInt(10, 100)

    return "+7($regionCode)$firstPart-$secondPart-$thirdPart"
}

fun isPostExists(viewModel: MainViewModel, userId: Int?): Boolean {
    val posts = viewModel.allPostResponse.value?.data
    if (posts != null) {
        for (post in posts) {
            if (post.userId == userId) {
                return true
            }
        }
    }
    return false
}



