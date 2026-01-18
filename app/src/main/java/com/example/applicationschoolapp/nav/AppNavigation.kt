package com.example.applicationschoolapp.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Adjust
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Person2
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.applicationschoolapp.utils.PERSON_ID_ARGUMENT
import com.example.applicationschoolapp.utils.PERSON_LOGIN_ARGUMENT
import com.example.applicationschoolapp.utils.PERSON_PASSWORD_ARGUMENT

const val ROOT_ROUTE = "ROOT"

interface BottomBar {

    fun getTitle(): String

    fun getIcon(): ImageVector
}

sealed class AppNavigation(val route: String) {

    object Auth : AppNavigation(Auth::class.simpleName.toString()) {
        object Login : AppNavigation(Login::class.simpleName.toString())
        object SignUp : AppNavigation(SignUp::class.simpleName.toString())
        object OpeningScreen : AppNavigation(OpeningScreen::class.simpleName.toString())
        object PersonData :
            AppNavigation(PersonData::class.simpleName.toString() + "/{$PERSON_LOGIN_ARGUMENT}/{$PERSON_PASSWORD_ARGUMENT}") {
            fun passLoginAndPassword(login: String?, password: String?): String {
                return PersonData::class.simpleName.toString() + "/$login/$password"
            }
        }
    }

    object SettingsScreens : AppNavigation(SettingsScreens::class.simpleName.toString()) {
        object LoginPasswordChange : AppNavigation(LoginPasswordChange::class.simpleName.toString())
    }


    object MasterScreens : AppNavigation(MasterScreens::class.simpleName.toString()) {

        object AboutApplications : AppNavigation(AboutApplications::class.simpleName.toString()),
            BottomBar {
            override fun getTitle(): String = "Заявки"


            override fun getIcon(): ImageVector = Icons.Default.QueryStats
        }

        object MasterProfile : AppNavigation(MasterProfile::class.simpleName.toString()),
            BottomBar {
            override fun getTitle(): String = "Профиль"

            override fun getIcon(): ImageVector = Icons.Filled.Person
        }

        object ApplicationInfo : AppNavigation(ApplicationInfo::class.simpleName.toString() + "/{$PERSON_ID_ARGUMENT}") {
            fun passId(id: Int?): String {
                return this.route.replace(
                    oldValue = "{$PERSON_ID_ARGUMENT}",
                    newValue = id.toString()
                )
            }
        }

        object SendApplication : AppNavigation(SendApplication::class.simpleName.toString()),
            BottomBar {
            override fun getTitle(): String = "Отправить заяку"

            override fun getIcon(): ImageVector = Icons.Filled.Add

        }

        object AllApplications : AppNavigation(AllApplications::class.simpleName.toString())

        object AwaitApplications : AppNavigation(AwaitApplications::class.simpleName.toString())

        object CompletedApplications :
            AppNavigation(CompletedApplications::class.simpleName.toString())

        object TodayApplications : AppNavigation(TodayApplications::class.simpleName.toString())

    }

    object AdminScreens : AppNavigation(AdminScreens::class.simpleName.toString()) {
        object AllTheUsers : AppNavigation(AllTheUsers::class.simpleName.toString()), BottomBar {
            override fun getTitle(): String = "Пользователи"

            override fun getIcon(): ImageVector = Icons.Filled.Person2
        }

        object AdminProfile : AppNavigation(AdminProfile::class.simpleName.toString()), BottomBar {
            override fun getTitle(): String = "Профиль"

            override fun getIcon(): ImageVector = Icons.Filled.Person
        }

        object UserInfo :
            AppNavigation(UserInfo::class.simpleName.toString() + "/{$PERSON_ID_ARGUMENT}") {
            fun passId(id: Int?): String {
                return this.route.replace(
                    oldValue = "{$PERSON_ID_ARGUMENT}",
                    newValue = id.toString()
                )
            }
        }
    }

    object UserScreens : AppNavigation(UserScreens::class.simpleName.toString()) {
        object AddApplication : AppNavigation(AddApplication::class.simpleName.toString()),
            BottomBar {
            override fun getTitle(): String = "Новая заявка"

            override fun getIcon(): ImageVector = Icons.Filled.AddCircleOutline

        }

        object UserProfile : AppNavigation(UserProfile::class.simpleName.toString()), BottomBar {
            override fun getTitle(): String = "Профиль"

            override fun getIcon(): ImageVector = Icons.Filled.Person

            /* fun passId(id: Int?): String {
                 return this.route.replace(
                     oldValue = "{$PERSON_ID_ARGUMENT}",
                     newValue = id.toString()
                 )
             }*/
        }
    }

    object NoRoleScreens : AppNavigation(NoRoleScreens::class.simpleName.toString()) {
        object NoRoleProfile : AppNavigation(NoRoleProfile::class.simpleName.toString()),
            BottomBar {
            override fun getTitle(): String = "Профиль"

            override fun getIcon(): ImageVector = Icons.Filled.Person

            /*fun passId(id: Int?): String {
                return this.route.replace(
                    oldValue = "{$PERSON_ID_ARGUMENT}",
                    newValue = id.toString()
                )
            }*/
        }
    }

    object LeaderScreens : AppNavigation(LeaderScreens::class.simpleName.toString()) {
        object DistributeApplication :
            AppNavigation(DistributeApplication::class.simpleName.toString() + "/{$PERSON_ID_ARGUMENT}") {
            fun passId(id: Int?): String {
                return this.route.replace(
                    oldValue = "{$PERSON_ID_ARGUMENT}",
                    newValue = id.toString()
                )
            }
            }

        object AllLeaderApplications :
            AppNavigation(AllLeaderApplications::class.simpleName.toString()), BottomBar {
            override fun getTitle(): String = "Мои заявки"

            override fun getIcon(): ImageVector = Icons.Filled.Apps

        }

        object LeaderProfile : AppNavigation(LeaderProfile::class.simpleName.toString()),
            BottomBar {
            override fun getTitle(): String = "Профиль"

            override fun getIcon(): ImageVector = Icons.Filled.Person

        }
    }
}