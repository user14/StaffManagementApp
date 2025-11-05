package com.puji.staffmanagementapp.domain.usecase

import com.puji.staffmanagementapp.core.util.ResultState
import com.puji.staffmanagementapp.domain.model.StaffPage
import com.puji.staffmanagementapp.domain.repository.StaffRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * Fetches a page of staff members from the repository.
 */
class GetStaffPageUseCase @Inject constructor(
    private val staffRepository: StaffRepository
) {
    operator fun invoke(page: Int): Flow<ResultState<StaffPage>> = flow {
        emit(ResultState.Loading)
        val staffPage = staffRepository.getStaffPage(page)
        emit(ResultState.Success(staffPage))
    }.catch { throwable ->
        emit(ResultState.Error(message = throwable.message.orEmpty(), throwable = throwable))
    }
}
