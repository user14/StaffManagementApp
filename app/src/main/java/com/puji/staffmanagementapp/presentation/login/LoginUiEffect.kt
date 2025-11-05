package com.puji.staffmanagementapp.presentation.login

/**
 * One-off navigation or message events for the Login screen.
 */
sealed class LoginUiEffect {
    data class NavigateToDirectory(val token: String) : LoginUiEffect()
}
