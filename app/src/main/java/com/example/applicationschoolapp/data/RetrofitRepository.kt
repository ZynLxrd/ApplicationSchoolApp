package com.example.applicationschoolapp.data

import com.example.applicationschoolapp.data.api.RemoteDataSource
import com.example.applicationschoolapp.data.api.model.*
import com.example.applicationschoolapp.utils.BaseApiResponse
import com.example.applicationschoolapp.utils.NetworkResult
import javax.inject.Inject

class RetrofitRepository @Inject constructor(private val remoteDataSource: RemoteDataSource) :
    BaseApiResponse() {

    suspend fun getAllAddresses(): NetworkResult<List<Address>> {
        return safeApiCall { remoteDataSource.getAllAddresses() }
    }

    suspend fun getAllApplications(): NetworkResult<List<Application>> {
        return safeApiCall { remoteDataSource.getAllApplications() }
    }

    suspend fun getAllApplicationHistories(): NetworkResult<List<ApplicationHistory>> {
        return safeApiCall { remoteDataSource.getAllApplicationHistories() }
    }

    suspend fun getAllDepartments(): NetworkResult<List<Department>> {
        return safeApiCall { remoteDataSource.getAllDepartments() }
    }

    suspend fun getAllEmployees(): NetworkResult<List<Employee>> {
        return safeApiCall { remoteDataSource.getAllEmployees() }
    }

    suspend fun getAllMessages(): NetworkResult<List<Message>> {
        return safeApiCall { remoteDataSource.getAllMessages() }
    }

    suspend fun getAllPhotos(): NetworkResult<List<Photo>> {
        return safeApiCall { remoteDataSource.getAllPhotos() }
    }

    suspend fun getAllPosts(): NetworkResult<List<Post>> {
        return safeApiCall { remoteDataSource.getAllPosts() }
    }

    suspend fun getAllRoles(): NetworkResult<List<Role>> {
        return safeApiCall { remoteDataSource.getAllRoles() }
    }

    suspend fun getAllStatuses(): NetworkResult<List<Status>> {
        return safeApiCall { remoteDataSource.getAllStatuses() }
    }

    suspend fun getAllUsers(): NetworkResult<List<User>> {
        return safeApiCall { remoteDataSource.getAllUsers() }
    }

    suspend fun postUser(body: User): NetworkResult<User> {
        return safeApiCall { remoteDataSource.postUser(body) }
    }

    suspend fun putUser(id: String, body: User): NetworkResult<User> {
        return safeApiCall { remoteDataSource.putUser(id, body) }
    }

    suspend fun getUserById(id: String): NetworkResult<User> {
        return safeApiCall { remoteDataSource.getUserById(id) }
    }

    suspend fun getRoleById(id: String): NetworkResult<Role> {
        return safeApiCall { remoteDataSource.getRoleById(id) }
    }

    suspend fun postPost(body: Post): NetworkResult<Post> {
        return safeApiCall { remoteDataSource.postPost(body) }
    }

    suspend fun putPost(id: String, body: Post): NetworkResult<Post> {
        return safeApiCall { remoteDataSource.putPost(id, body) }
    }

    suspend fun putApplication(id: String, body: Application): NetworkResult<Application> {
        return safeApiCall { remoteDataSource.putApplication(id, body) }
    }

    suspend fun postApplication(body: Application): NetworkResult<Application> {
        return safeApiCall { remoteDataSource.postApplication(body) }
    }

    suspend fun postPhoto(body: Photo): NetworkResult<Photo> {
        return safeApiCall { remoteDataSource.postPhoto(body) }
    }

    suspend fun postApplicationHistory(body: ApplicationHistory): NetworkResult<ApplicationHistory> {
        return safeApiCall { remoteDataSource.postApplicationHistory(body) }
    }

    suspend fun postMessage(body: Message): NetworkResult<Message> {
        return safeApiCall { remoteDataSource.postMessage(body) }
    }
}