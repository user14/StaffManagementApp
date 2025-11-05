package com.puji.staffmanagementapp.data.repository

import com.puji.staffmanagementapp.core.network.NetworkConfig
import com.puji.staffmanagementapp.data.remote.api.ReqResApi
import com.puji.staffmanagementapp.data.remote.dto.LoginRequestDto
import com.puji.staffmanagementapp.data.remote.dto.LoginResponseDto
import com.puji.staffmanagementapp.util.MainDispatcherRule
import com.puji.staffmanagementapp.util.TestDispatcherProvider
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class AuthRepositoryImplTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private val api: ReqResApi = mockk()
    private val repository = AuthRepositoryImpl(
        api = api,
        dispatcherProvider = TestDispatcherProvider(dispatcherRule.dispatcher)
    )

    @Test
    fun `login returns token on success`() = runTest {
        val email = "eve.holt@reqres.in"
        val password = "cityslicka"
        val expectedToken = "QpwL5tke4Pnpja7X4"
        coEvery {
            api.login(LoginRequestDto(email, password), NetworkConfig.LOGIN_DELAY_SECONDS)
        } returns LoginResponseDto(expectedToken)

        val result = repository.login(email, password)

        assertEquals(expectedToken, result.token)
        coVerify {
            api.login(LoginRequestDto(email, password), NetworkConfig.LOGIN_DELAY_SECONDS)
        }
    }

    @Test(expected = IOException::class)
    fun `login rethrows IOException on http error`() = runTest {
        val email = "invalid@reqres.in"
        val password = "wrongpass"
        val errorBody = """{"error":"user not found"}"""
            .toResponseBody("application/json".toMediaType())
        coEvery {
            api.login(LoginRequestDto(email, password), NetworkConfig.LOGIN_DELAY_SECONDS)
        } throws HttpException(
            Response.error<String>(400, errorBody)
        )

        repository.login(email, password)
    }
}
