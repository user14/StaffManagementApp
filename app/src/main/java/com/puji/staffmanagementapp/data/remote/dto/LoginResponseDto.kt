package com.puji.staffmanagementapp.data.remote.dto

import com.puji.staffmanagementapp.domain.model.LoginToken

/**
 * DTO for login responses.
 */
data class LoginResponseDto(
    val token: String
) {
    fun toDomain(): LoginToken = LoginToken(token = token)
}
