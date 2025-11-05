package com.puji.staffmanagementapp.domain.usecase

import com.puji.staffmanagementapp.core.util.ResultState
import com.puji.staffmanagementapp.domain.model.LoginToken
import com.puji.staffmanagementapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * Executes the login operation while emitting UI-friendly state updates.
 */
class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(email: String, password: String): Flow<ResultState<LoginToken>> = flow {
        emit(ResultState.Loading)
        val token = authRepository.login(email, password)
        emit(ResultState.Success(token))
    }.catch { throwable ->
        emit(ResultState.Error(message = throwable.message.orEmpty(), throwable = throwable))
    }
}
