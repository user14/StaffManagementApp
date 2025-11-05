package com.puji.staffmanagementapp.data.remote.api

import com.puji.staffmanagementapp.data.remote.dto.LoginRequestDto
import com.puji.staffmanagementapp.data.remote.dto.LoginResponseDto
import com.puji.staffmanagementapp.data.remote.dto.StaffResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * Retrofit service definition for ReqRes endpoints.
 */
interface ReqResApi {

    @POST("login")
    suspend fun login(
        @Body request: LoginRequestDto,
        @Query("delay") delay: Int
    ): LoginResponseDto

    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int
    ): StaffResponseDto
}
