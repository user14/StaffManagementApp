package com.puji.staffmanagementapp.data.repository

import com.puji.staffmanagementapp.core.network.NetworkConfig
import com.puji.staffmanagementapp.core.util.DispatcherProvider
import com.puji.staffmanagementapp.data.remote.api.ReqResApi
import com.puji.staffmanagementapp.data.remote.dto.LoginRequestDto
import com.puji.staffmanagementapp.domain.model.LoginToken
import com.puji.staffmanagementapp.domain.repository.AuthRepository
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Concrete implementation of [AuthRepository] backed by the ReqRes API.
 */
class AuthRepositoryImpl @Inject constructor(
    private val api: ReqResApi,
    private val dispatcherProvider: DispatcherProvider
) : AuthRepository {

    override suspend fun login(email: String, password: String): LoginToken =
        withContext(dispatcherProvider.io) {
            try {
                val response = api.login(
                    request = LoginRequestDto(email = email, password = password),
                    delay = NetworkConfig.LOGIN_DELAY_SECONDS
                )
                response.toDomain()
            } catch (exception: HttpException) {
                throw IOException(
                    exception.response()?.errorBody()?.string().orEmpty()
                        .ifBlank { "Unable to login. Please try again." },
                    exception
                )
            } catch (exception: IOException) {
                throw IOException("Check your connection and try again.", exception)
            }
        }
}
