package com.example.applicationschoolapp.data.api

import com.example.applicationschoolapp.data.api.model.Application
import com.example.applicationschoolapp.data.api.model.ApplicationHistory
import com.example.applicationschoolapp.data.api.model.Message
import com.example.applicationschoolapp.data.api.model.Photo
import com.example.applicationschoolapp.data.api.model.Post
import com.example.applicationschoolapp.data.api.model.User
import javax.inject.Inject

class RemoteDataSource @Inject constructor(private val retrofitInterface: RetrofitInterface) {

    suspend fun getAllAddresses() = retrofitInterface.getAllAddresses()

    suspend fun getAllApplications() = retrofitInterface.getAllApplications()

    suspend fun getAllApplicationHistories() = retrofitInterface.getAllApplicationHistories()

    suspend fun getAllDepartments() = retrofitInterface.getAllDepartments()

    suspend fun getAllEmployees() = retrofitInterface.getAllEmployees()

    suspend fun getAllMessages() = retrofitInterface.getAllMessages()

    suspend fun getAllPhotos() = retrofitInterface.getAllPhotos()

    suspend fun getAllPosts() = retrofitInterface.getAllPosts()

    suspend fun getAllRoles() = retrofitInterface.getAllRoles()

    suspend fun getAllStatuses() = retrofitInterface.getAllStatuses()

    suspend fun getAllUsers() = retrofitInterface.getAllUsers()

    suspend fun postUser(body: User) = retrofitInterface.postUser(body)

    suspend fun putUser(id: String, body: User) = retrofitInterface.putUser(id, body)

    suspend fun getUserById(id: String) = retrofitInterface.getUserById(id)

    suspend fun getRoleById(id: String) = retrofitInterface.getRoleById(id)

    suspend fun postPost(body: Post) = retrofitInterface.postPost(body)

    suspend fun putPost(id: String, body: Post) = retrofitInterface.putPost(id, body)

    suspend fun putApplication(id: String, body: Application) = retrofitInterface.putApplication(id, body)

    suspend fun postApplication(body: Application) = retrofitInterface.postApplication(body)

    suspend fun postPhoto(body: Photo) = retrofitInterface.postPhoto(body)

    suspend fun postApplicationHistory(body: ApplicationHistory) = retrofitInterface.postApplicationHistory(body)

    suspend fun postMessage(body: Message) = retrofitInterface.postMessage(body)







}