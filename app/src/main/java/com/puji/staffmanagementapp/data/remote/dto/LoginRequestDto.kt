package com.puji.staffmanagementapp.data.remote.dto

/**
 * Request payload for login endpoint.
 */
data class LoginRequestDto(
    val email: String,
    val password: String
)
