package com.example.applicationschoolapp.utils.func

import android.content.Context
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel
import io.paperdb.Paper


val AppContext = staticCompositionLocalOf<Context> { error("No Context provided") }

@Composable
fun MyApp(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        AppContext provides LocalContext.current
    ) {
        content()
    }
}

fun login(user: User?) {
    user?.let { Paper.book("Account").write("login", it) }
}

fun logout() {
    Paper.book("Account").delete("login")
    Paper.book("PersonData").delete("user")
    Log.d("Account", "log out")
}

fun isLogin(): Boolean {
    Paper.book("Account").read<User>("login").let {
        if (it != null) {
            Log.d("Account", "Loggined in: $it")
            return true
        } else {
            Log.d("Account", "No login: $it")
            return false
        }
    }
}

fun getUsers(): User? {
    return Paper.book("Account").read("login")
}





fun isValidUser(login: String, password: String): Boolean {
    val loginRegex = "^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$".toRegex()
    val passwordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=\\S+\$).{8,}$".toRegex()

    return login.matches(loginRegex) && password.matches(passwordRegex)
}


fun logInUser(user: User?, password: String): String {
    return if (user != null && hashPassword(password) == user.userPassword) {
        login(user)
        "Success"
    } else if (user != null && hashPassword(password) != user.userPassword) {
        "Passwords not matches"
    } else {
        "User not found!"
    }
}


fun getCurrentUserRole(viewModel: MainViewModel): String? {
    val posts = viewModel.allPostResponse.value?.data
    val roles = viewModel.allRoleResponse.value?.data
    val user: User? = Paper.book("Account").read("login")
    val post = posts?.firstOrNull { it.userId == user?.idUser }
    val role = roles?.firstOrNull { it.idRole == post?.roleId }
    return role?.roleName
}



