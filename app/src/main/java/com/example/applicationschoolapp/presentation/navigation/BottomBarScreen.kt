package com.example.applicationschoolapp.presentation.navigation

import com.example.applicationschoolapp.R
import com.example.applicationschoolapp.utils.PERSON_ID_ARGUMENT

sealed class BottomBarScreen(
    val route: String,
    val title: String,
    val icon: Int = R.drawable.house
) {
    object AboutApplications : BottomBarScreen(
        route = "aboutapplications",
        title = "AboutApplications",
        icon = R.drawable.piechart
    )

    object AllApplications : BottomBarScreen(
        route = "allapplications",
        title = "AllApplications"
    )

    object Login : BottomBarScreen(
        route = "login",
        title = "Login"
    )

    object OpeningScreen : BottomBarScreen(
        route = "openingscreen",
        title = "OpeningScreen"
    )

    object Profile : BottomBarScreen(
        route = "profile/{id}",
        title = "Profile",
        icon = R.drawable.user
    ) {
        fun passId(id: Int?) : String {
            return this.route.replace(oldValue = "{$PERSON_ID_ARGUMENT}", newValue = id.toString())
        }
    }

    object Registration : BottomBarScreen(
        route = "registration",
        title = "Registration"
    )

    object Settings : BottomBarScreen(
        route = "settings",
        title = "Settings"
    )

    object ApplicationInfo : BottomBarScreen(
        route = "applicationinfo",
        title = "ApplicationInfo"
    )

    object SendApplication : BottomBarScreen(
        route = "sendapplication",
        title = "SendApplication"
    )

    object PersonalInfo : BottomBarScreen(
        route = "personalinfo",
        title = "PersonalInfo"
    )

    object CompletedApplications : BottomBarScreen(
        route = "completedapplications",
        title = "CompletedApplications"
    )
    object TodayApplications : BottomBarScreen(
        route = "todayapplications",
        title = "TodayApplications"
    )
    object AwaitApplications : BottomBarScreen(
        route = "awaitapplications",
        title = "AwaitApplications"
    )
    object PersonData : BottomBarScreen(
        route = "persondata/{$PERSON_ID_ARGUMENT}",
        title = "PersonData"
    ) {
        fun passId(id: Int?): String {
            return this.route.replace(oldValue = "{$PERSON_ID_ARGUMENT}", newValue = id.toString())
        }
    }

}

