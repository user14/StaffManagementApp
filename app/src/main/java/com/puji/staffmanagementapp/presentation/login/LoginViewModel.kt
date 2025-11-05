package com.puji.staffmanagementapp.presentation.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.puji.staffmanagementapp.core.util.ResultState
import com.puji.staffmanagementapp.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

/**
 * ViewModel responsible for handling login state and events.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _effects = Channel<LoginUiEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onEmailChanged(email: String) {
        _uiState.value = _uiState.value.copy(
            email = email,
            isEmailValid = true
        )
    }

    fun onPasswordChanged(password: String) {
        _uiState.value = _uiState.value.copy(
            password = password,
            isPasswordValid = true
        )
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    fun login() {
        val state = _uiState.value
        val isEmailValid = validateEmail(state.email)
        val isPasswordValid = validatePassword(state.password)

        if (!isEmailValid || !isPasswordValid) {
            _uiState.value = state.copy(
                isEmailValid = isEmailValid,
                isPasswordValid = isPasswordValid
            )
            return
        }

        viewModelScope.launch {
            loginUseCase(state.email.trim(), state.password.trim()).collect { result ->
                when (result) {
                    ResultState.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            errorMessage = null
                        )
                    }

                    is ResultState.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = null
                        )
                        _effects.send(LoginUiEffect.NavigateToDirectory(result.data.token))
                    }

                    is ResultState.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = result.message.ifBlank { "Login failed. Please try again." }
                        )
                    }
                }
            }
        }
    }

    private fun validateEmail(email: String): Boolean =
        Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()

    private fun validatePassword(password: String): Boolean =
        password.matches(PASSWORD_REGEX)

    companion object {
        private val PASSWORD_REGEX = Regex("^[A-Za-z0-9]{6,10}\$")
    }
}
