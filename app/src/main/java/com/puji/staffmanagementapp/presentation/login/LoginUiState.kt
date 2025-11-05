package com.puji.staffmanagementapp.presentation.login

/**
 * Immutable representation of the Login screen UI.
 */
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isEmailValid: Boolean = true,
    val isPasswordValid: Boolean = true,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    val isFormValid: Boolean
        get() = email.isNotBlank() && password.isNotBlank() && isEmailValid && isPasswordValid
}
