package com.puji.staffmanagementapp.data.repository

import com.puji.staffmanagementapp.data.remote.api.ReqResApi
import com.puji.staffmanagementapp.data.remote.dto.StaffMemberDto
import com.puji.staffmanagementapp.data.remote.dto.StaffResponseDto
import com.puji.staffmanagementapp.util.MainDispatcherRule
import com.puji.staffmanagementapp.util.TestDispatcherProvider
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class StaffRepositoryImplTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private val api: ReqResApi = mockk()
    private val repository = StaffRepositoryImpl(
        api = api,
        dispatcherProvider = TestDispatcherProvider(dispatcherRule.dispatcher)
    )

    @Test
    fun `getStaffPage returns mapped domain model`() = runTest {
        val dto = StaffResponseDto(
            page = 1,
            totalPages = 2,
            data = listOf(
                StaffMemberDto(
                    id = 1,
                    email = "george.bluth@reqres.in",
                    firstName = "George",
                    lastName = "Bluth",
                    avatar = "https://reqres.in/img/faces/1-image.jpg"
                )
            )
        )
        coEvery { api.getUsers(page = 1) } returns dto

        val page = repository.getStaffPage(1)

        coVerify { api.getUsers(page = 1) }
        assertEquals(1, page.members.size)
        assertEquals("George", page.members.first().firstName)
        assertTrue(page.isLastPage.not())
    }

    @Test(expected = IOException::class)
    fun `getStaffPage throws IOException on http error`() = runTest {
        val errorBody = """{"error":"something went wrong"}"""
            .toResponseBody("application/json".toMediaType())
        coEvery { api.getUsers(page = 2) } throws HttpException(
            Response.error<String>(500, errorBody)
        )

        repository.getStaffPage(2)
    }
}
