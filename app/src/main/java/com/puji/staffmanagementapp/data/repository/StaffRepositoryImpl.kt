package com.puji.staffmanagementapp.data.repository

import com.puji.staffmanagementapp.core.util.DispatcherProvider
import com.puji.staffmanagementapp.data.remote.api.ReqResApi
import com.puji.staffmanagementapp.domain.model.StaffPage
import com.puji.staffmanagementapp.domain.repository.StaffRepository
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Implementation of [StaffRepository] using the ReqRes API.
 */
class StaffRepositoryImpl @Inject constructor(
    private val api: ReqResApi,
    private val dispatcherProvider: DispatcherProvider
) : StaffRepository {

    override suspend fun getStaffPage(page: Int): StaffPage = withContext(dispatcherProvider.io) {
        try {
            api.getUsers(page = page).toDomain()
        } catch (exception: HttpException) {
            throw IOException(
                exception.response()?.errorBody()?.string().orEmpty()
                    .ifBlank { "Unable to load staff members." },
                exception
            )
        } catch (exception: IOException) {
            throw IOException("Check your connection and try again.", exception)
        }
    }
}
