package com.example.applicationschoolapp.data.api

import com.example.applicationschoolapp.data.api.model.*
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface RetrofitInterface {

    @GET("Addresses")
    suspend fun getAllAddresses(): Response<List<Address>>

    @GET("Users")
    suspend fun getAllUsers(): Response<List<User>>

    @GET("Status")
    suspend fun getAllStatuses(): Response<List<Status>>

    @GET("Roles")
    suspend fun getAllRoles(): Response<List<Role>>

    @GET("Posts")
    suspend fun getAllPosts(): Response<List<Post>>

    @GET("Photos")
    suspend fun getAllPhotos(): Response<List<Photo>>

    @GET("Messages")
    suspend fun getAllMessages(): Response<List<Message>>

    @GET("Employees")
    suspend fun getAllEmployees(): Response<List<Employee>>

    @GET("Departments")
    suspend fun getAllDepartments(): Response<List<Department>>

    @GET("ApplicationHistories")
    suspend fun getAllApplicationHistories(): Response<List<ApplicationHistory>>

    @GET("Applications")
    suspend fun getAllApplications(): Response<List<Application>>


    @POST("Users")
    suspend fun postUser(@Body body: User): Response<User>

    @PUT("Users/{id}")
    suspend fun putUser(@Path("id") id: String, @Body body: User): Response<User>

    @GET("Users/{id}")
    suspend fun getUserById(@Path("id") id: String): Response<User>

    @GET("Roles/{id}")
    suspend fun getRoleById(@Path("id") id: String): Response<Role>

    @POST("Posts")
    suspend fun postPost(@Body body: Post): Response<Post>

    @PUT("Posts/{id}")
    suspend fun putPost(@Path("id") id: String, @Body body: Post): Response<Post>

    @POST("Applications")
    suspend fun postApplication(@Body body: Application): Response<Application>

    @POST("Photos")
    suspend fun postPhoto(@Body body: Photo): Response<Photo>

    @POST("ApplicationHistories")
    suspend fun postApplicationHistory(@Body body: ApplicationHistory): Response<ApplicationHistory>

    @POST("Messages")
    suspend fun postMessage(@Body body: Message): Response<Message>

    @PUT("Applications/{id}")
    suspend fun putApplication(@Path("id") id: String, @Body body: Application) : Response<Application>

}