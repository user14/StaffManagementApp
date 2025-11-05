package com.puji.staffmanagementapp.presentation.login

import com.puji.staffmanagementapp.core.util.ResultState
import com.puji.staffmanagementapp.domain.model.LoginToken
import com.puji.staffmanagementapp.domain.usecase.LoginUseCase
import com.puji.staffmanagementapp.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class LoginViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private val loginUseCase: LoginUseCase = mockk()

    @Test
    fun `login success emits navigation effect`() = runTest {
        val token = "QpwL5tke4Pnpja7X4"
        coEvery { loginUseCase.invoke(any(), any()) } returns flow {
            emit(ResultState.Loading)
            emit(ResultState.Success(LoginToken(token)))
        }
        val viewModel = LoginViewModel(loginUseCase)
        val effects = mutableListOf<LoginUiEffect>()
        val job = launch {
            viewModel.effects.collect { effects.add(it) }
        }

        viewModel.onEmailChanged("eve.holt@reqres.in")
        viewModel.onPasswordChanged("cityslicka")
        viewModel.login()
        advanceUntilIdle()

        assertTrue(effects.any { it is LoginUiEffect.NavigateToDirectory && it.token == token })
        job.cancel()
    }

    @Test
    fun `invalid email updates validation state and prevents login`() = runTest {
        coEvery { loginUseCase.invoke(any(), any()) } returns flow { emit(ResultState.Loading) }
        val viewModel = LoginViewModel(loginUseCase)

        viewModel.onEmailChanged("invalid-email")
        viewModel.onPasswordChanged("abc123")
        viewModel.login()
        advanceUntilIdle()

        assertFalse(viewModel.uiState.value.isEmailValid)
        coVerify(exactly = 0) { loginUseCase.invoke(any(), any()) }
    }

    @Test
    fun `error from use case sets ui error message`() = runTest {
        coEvery { loginUseCase.invoke(any(), any()) } returns flow {
            emit(ResultState.Loading)
            emit(ResultState.Error("Server error"))
        }
        val viewModel = LoginViewModel(loginUseCase)

        viewModel.onEmailChanged("eve.holt@reqres.in")
        viewModel.onPasswordChanged("cityslicka")
        viewModel.login()
        advanceUntilIdle()

        assertEquals("Server error", viewModel.uiState.value.errorMessage)
    }
}
