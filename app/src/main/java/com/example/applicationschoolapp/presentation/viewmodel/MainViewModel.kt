package com.example.applicationschoolapp.presentation.viewmodel

import androidx.lifecycle.*
import com.example.applicationschoolapp.data.api.model.*
import com.example.applicationschoolapp.domain.usecases.get.GetAllAddressesUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllApplicationHistoriesUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllApplicationsUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllDepartmentsUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllEmployeesUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllMessagesUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllPhotosUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllPostsUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllRolesUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllStatusesUseCase
import com.example.applicationschoolapp.domain.usecases.get.GetAllUsersUseCase
import com.example.applicationschoolapp.domain.usecases.getbyid.GetRoleByIdUseCase
import com.example.applicationschoolapp.domain.usecases.getbyid.GetUserByIdUseCase
import com.example.applicationschoolapp.domain.usecases.post.PostApplicationHistoryUseCase
import com.example.applicationschoolapp.domain.usecases.post.PostApplicationUseCase
import com.example.applicationschoolapp.domain.usecases.post.PostMessageUseCase
import com.example.applicationschoolapp.domain.usecases.post.PostPhotoUseCase
import com.example.applicationschoolapp.domain.usecases.post.PostPostUseCase
import com.example.applicationschoolapp.domain.usecases.post.PostUserUseCase
import com.example.applicationschoolapp.domain.usecases.put.PutApplicationUseCase
import com.example.applicationschoolapp.domain.usecases.put.PutPostUseCase
import com.example.applicationschoolapp.domain.usecases.put.PutUserUseCase
import com.example.applicationschoolapp.utils.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainViewModel @Inject constructor(

    private val getAllAddressesUseCase: GetAllAddressesUseCase,
    private val getAllApplicationsUseCase: GetAllApplicationsUseCase,
    private val getAllApplicationHistoriesUseCase: GetAllApplicationHistoriesUseCase,
    private val getAllDepartmentsUseCase: GetAllDepartmentsUseCase,
    private val getAllEmployeesUseCase: GetAllEmployeesUseCase,
    private val getAllMessagesUseCase: GetAllMessagesUseCase,
    private val getAllPhotosUseCase: GetAllPhotosUseCase,
    private val getAllPostsUseCase: GetAllPostsUseCase,
    private val getAllRolesUseCase: GetAllRolesUseCase,
    private val getAllStatusesUseCase: GetAllStatusesUseCase,
    private val getAllUsersUseCase: GetAllUsersUseCase,
    private val postUserUseCase: PostUserUseCase,
    private val putUserUseCase: PutUserUseCase,
    private val getUserByIdUseCase: GetUserByIdUseCase,
    private val getRoleByIdUseCase: GetRoleByIdUseCase,
    private val postPostUseCase: PostPostUseCase,
    private val putPostUseCase: PutPostUseCase,
    private val postApplicationUseCase: PostApplicationUseCase,
    private val postPhotoUseCase: PostPhotoUseCase,
    private val postApplicationHistoryUseCase: PostApplicationHistoryUseCase,
    private val postMessageUseCase: PostMessageUseCase,
    private val putApplicationUseCase: PutApplicationUseCase,


    ) : ViewModel() {

    private val _allAddressesResponse = MutableLiveData<NetworkResult<List<Address>>>()
    val allAddressResponse: LiveData<NetworkResult<List<Address>>>
        get() = _allAddressesResponse

    private val _allApplicationsResponse = MutableLiveData<NetworkResult<List<Application>>>()
    val allApplicationResponse: LiveData<NetworkResult<List<Application>>>
        get() = _allApplicationsResponse

    private val _allApplicationHistoriesResponse =
        MutableLiveData<NetworkResult<List<ApplicationHistory>>>()
    val allApplicationHistory: LiveData<NetworkResult<List<ApplicationHistory>>>
        get() = _allApplicationHistoriesResponse

    private val _allDepartmentsResponse = MutableLiveData<NetworkResult<List<Department>>>()
    val allDepartmentResponse: LiveData<NetworkResult<List<Department>>>
        get() = _allDepartmentsResponse

    private val _allEmployeesResponse = MutableLiveData<NetworkResult<List<Employee>>>()
    val allEmployeeResponse: LiveData<NetworkResult<List<Employee>>>
        get() = _allEmployeesResponse

    private val _allMessagesResponse = MutableLiveData<NetworkResult<List<Message>>>()
    val allMessageResponse: LiveData<NetworkResult<List<Message>>>
        get() = _allMessagesResponse

    private val _allPhotosResponse = MutableLiveData<NetworkResult<List<Photo>>>()
    val allPhotoResponse: LiveData<NetworkResult<List<Photo>>>
        get() = _allPhotosResponse

    private val _allPostsResponse = MutableLiveData<NetworkResult<List<Post>>>()
    val allPostResponse: LiveData<NetworkResult<List<Post>>>
        get() = _allPostsResponse

    private val _allRolesResponse = MutableLiveData<NetworkResult<List<Role>>>()
    val allRoleResponse: LiveData<NetworkResult<List<Role>>>
        get() = _allRolesResponse

    private val _allStatusesResponse = MutableLiveData<NetworkResult<List<Status>>>()
    val allStatusResponse: LiveData<NetworkResult<List<Status>>>
        get() = _allStatusesResponse

    private val _allUsersResponse = MutableLiveData<NetworkResult<List<User>>>()
    val allUserResponse: LiveData<NetworkResult<List<User>>>
        get() = _allUsersResponse


    init {
        getAllAddresses()
        getAllApplications()
        getAllApplicationHistories()
        getAllDepartments()
        getAllEmployees()
        getAllMessages()
        getAllPhotos()
        getAllPosts()
        getAllRoles()
        getAllStatuses()
        getAllUsers()
    }

    private fun getAllAddresses() {
        viewModelScope.launch {
            getAllAddressesUseCase.invoke().let {
                _allAddressesResponse.value = it
            }
        }
    }

    private fun getAllApplications() {
        viewModelScope.launch {
            getAllApplicationsUseCase.invoke().let {
                _allApplicationsResponse.value = it
            }
        }
    }

    private fun getAllApplicationHistories() {
        viewModelScope.launch {
            getAllApplicationHistoriesUseCase.invoke().let {
                _allApplicationHistoriesResponse.value = it
            }
        }
    }

    private fun getAllDepartments() {
        viewModelScope.launch {
            getAllDepartmentsUseCase.invoke().let {
                _allDepartmentsResponse.value = it
            }
        }
    }

    private fun getAllEmployees() {
        viewModelScope.launch {
            getAllEmployeesUseCase.invoke().let {
                _allEmployeesResponse.value = it
            }
        }
    }

    private fun getAllMessages() {
        viewModelScope.launch {
            getAllMessagesUseCase.invoke().let {
                _allMessagesResponse.value = it
            }
        }
    }

    private fun getAllPhotos() {
        viewModelScope.launch {
            getAllPhotosUseCase.invoke().let {
                _allPhotosResponse.value = it
            }
        }
    }

    private fun getAllPosts() {
        viewModelScope.launch {
            getAllPostsUseCase.invoke().let {
                _allPostsResponse.value = it
            }
        }
    }

    private fun getAllRoles() {
        viewModelScope.launch {
            getAllRolesUseCase.invoke().let {
                _allRolesResponse.value = it
            }
        }
    }

    private fun getAllStatuses() {
        viewModelScope.launch {
            getAllStatusesUseCase.invoke().let {
                _allStatusesResponse.value = it
            }
        }
    }

    private fun getAllUsers() {
        viewModelScope.launch {
            getAllUsersUseCase.invoke().let {
                _allUsersResponse.value = it
            }
        }
    }

    fun postUser(user: User) {
        viewModelScope.launch {
            postUserUseCase.invoke(user)
        }
    }

    fun postPost(post: Post) {
        viewModelScope.launch {
            postPostUseCase.invoke(post)
        }
    }

    fun postApplication(application: Application) {
        viewModelScope.launch {
            postApplicationUseCase.invoke(application)
        }
    }

    fun putUser(id: String, user: User) {
        viewModelScope.launch {
            putUserUseCase.invoke(id = id, body = user)
        }
    }

    fun putPost(id: String, post: Post) {
        viewModelScope.launch {
            putPostUseCase.invoke(id = id, body = post)
        }
    }

    fun postPhoto(photo: Photo) {
        viewModelScope.launch {
            postPhotoUseCase.invoke(body = photo)
        }
    }

    fun postApplicationHistory(applicationHistory: ApplicationHistory) {
        viewModelScope.launch {
            postApplicationHistoryUseCase.invoke(body = applicationHistory)
        }
    }

    fun postMessage(message: Message) {
        viewModelScope.launch {
            postMessageUseCase.invoke(message)
        }
    }

    fun putApplication(id: String, application: Application) {
        viewModelScope.launch {
            putApplicationUseCase.invoke(id, application)
        }
    }


}
