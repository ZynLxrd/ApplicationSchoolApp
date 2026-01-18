package com.example.applicationschoolapp.utils.func

import com.example.applicationschoolapp.data.api.model.Application
import com.example.applicationschoolapp.data.api.model.ApplicationHistory
import com.example.applicationschoolapp.data.api.model.Post
import com.example.applicationschoolapp.data.api.model.User
import com.example.applicationschoolapp.presentation.viewmodel.MainViewModel

fun getOnlyMyApplications(viewModel: MainViewModel, userId: Int?): List<Application> {
    val applications = viewModel.allApplicationResponse.value?.data
    val myApplications = mutableListOf<Application>()
    if (applications != null) {
        for (application in applications) {
            if (application.userId == userId) {
                myApplications.add(application)
            }
        }
    }
    return myApplications
}

fun getOnlyMyApplicationsHistories(viewModel: MainViewModel, userId: Int?): List<ApplicationHistory> {
    val applicationHistories = viewModel.allApplicationHistory.value?.data
    val myApplications = mutableListOf<ApplicationHistory>()
    if (applicationHistories != null) {
        for (application in applicationHistories) {
            if (application.userId == userId) {
                myApplications.add(application)
            }
        }
    }
    return myApplications
}

fun getOnlyAwaitApplications(
    viewModel: MainViewModel,
    myApplications: List<Application>
): List<Application> {
    val applicationHistories = viewModel.allApplicationHistory.value?.data
    val awaitApplications = mutableListOf<Application>()
    if (applicationHistories != null) {
        for (history in applicationHistories) for (application in myApplications) {
            if (history.statusId == 1 && history.applicationId == application.idApplication) {
                awaitApplications.add(application)
            }
        }
    }
    return awaitApplications
}

fun getOnlyAwaitApplicationHistories(
    viewModel: MainViewModel,
    myApplications: List<ApplicationHistory>
): List<ApplicationHistory> {
    val awaitApplications = mutableListOf<ApplicationHistory>()
    if (myApplications != null) {
        for (history in myApplications) {
            if (history.statusId == 1) {
                awaitApplications.add(history)
            }
        }
    }
    return awaitApplications
}

fun getOnlyCompletedApplications(
    viewModel: MainViewModel,
    myApplications: List<Application>
): List<Application> {
    val applicationHistories = viewModel.allApplicationHistory.value?.data
    val awaitApplications = mutableListOf<Application>()
    if (applicationHistories != null) {
        for (history in applicationHistories) for (application in myApplications) {
            if (history.statusId == 2 && history.applicationId == application.idApplication) {
                awaitApplications.add(application)
            }
        }
    }
    return awaitApplications
}


fun getOnlyCompletedApplicationHistories(
    viewModel: MainViewModel,
    myApplications: List<ApplicationHistory>
): List<ApplicationHistory> {
    val completed = mutableListOf<ApplicationHistory>()
    if (myApplications != null) {
         for (application in myApplications) {
            if (application.statusId == 2) {
                completed.add(application)
            }
        }
    }
    return completed
}

fun getSentFromMeApplications(
    viewModel: MainViewModel,
    userId: Int?
): MutableList<ApplicationHistory> {
    val applicationHistories = viewModel.allApplicationHistory.value?.data
    val myApplicationHistories = mutableListOf<ApplicationHistory>()
    if (applicationHistories != null) {
        for (apl in applicationHistories) {
            if (apl.userId == userId) {
                myApplicationHistories.add(apl)
            }
        }
    }
    return myApplicationHistories
}


fun getLeadersByDepartment(departmentName: String, viewModel: MainViewModel, roleName: String): List<User> {
    val departmentId = viewModel.allDepartmentResponse.value?.data?.firstOrNull { it.departmentName == departmentName }?.idDepartment
    val usersFromEmployee = viewModel.allEmployeeResponse.value?.data?.filter { it.departmentId == departmentId }
    val posts = viewModel.allPostResponse.value?.data
    val usersFromPost = mutableListOf<Post>()
    if (usersFromEmployee != null) {
        for (user in usersFromEmployee) {
            if (posts != null) {
                for (post in posts) {
                    if (user.userId == post.userId) {
                        usersFromPost.add(post)
                    }
                }
            }
        }
    }
    val roleId = viewModel.allRoleResponse.value?.data?.firstOrNull { it.roleName == roleName }?.idRole
    val leadersByDepartment = mutableListOf<Post>()
    val users = viewModel.allUserResponse.value?.data
    val finish = mutableListOf<User>()
    for (u in usersFromPost) {
        if (u.roleId == roleId) {
            leadersByDepartment.add(u)
        }
    }
    if (users != null) {
        for (userer in users) {
            for (lbd in leadersByDepartment) {
                if (userer.idUser == lbd.userId) {
                    finish.add(userer)
                }
            }
        }
    }
    return finish
}