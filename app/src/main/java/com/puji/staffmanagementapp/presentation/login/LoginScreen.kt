package com.puji.staffmanagementapp.presentation.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.puji.staffmanagementapp.presentation.components.ErrorDialog
import com.puji.staffmanagementapp.presentation.components.InputField
import com.puji.staffmanagementapp.presentation.components.PrimaryButton
import kotlinx.coroutines.flow.collectLatest

/**
 * Login screen implemented fully with Jetpack Compose.
 */
@Composable
fun LoginScreen(
    onNavigateToDirectory: (String) -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effects.collectLatest { effect ->
            when (effect) {
                is LoginUiEffect.NavigateToDirectory -> onNavigateToDirectory(effect.token)
            }
        }
    }

    uiState.errorMessage?.let { errorMessage ->
        ErrorDialog(
            message = errorMessage,
            onDismiss = { viewModel.clearError() },
            onRetry = {
                viewModel.clearError()
                viewModel.login()
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Welcome back",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Please sign in to continue",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(32.dp))

        InputField(
            value = uiState.email,
            onValueChange = viewModel::onEmailChanged,
            label = "Email",
            modifier = Modifier.fillMaxWidth(),
            isError = !uiState.isEmailValid,
            supportingText = if (!uiState.isEmailValid) "Enter a valid email address" else null,
            keyboardType = KeyboardType.Email
        )
        Spacer(modifier = Modifier.height(16.dp))
        InputField(
            value = uiState.password,
            onValueChange = viewModel::onPasswordChanged,
            label = "Password",
            modifier = Modifier.fillMaxWidth(),
            isPassword = true,
            isError = !uiState.isPasswordValid,
            supportingText = if (!uiState.isPasswordValid) {
                "Password must be 6-10 characters and include letters or numbers"
            } else {
                null
            },
            keyboardType = KeyboardType.Password
        )
        Spacer(modifier = Modifier.height(24.dp))
        PrimaryButton(
            text = "Login",
            enabled = uiState.isFormValid,
            isLoading = uiState.isLoading,
            onClick = { viewModel.login() }
        )
    }
}
