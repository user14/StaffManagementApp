package com.puji.staffmanagementapp.domain.repository

import com.puji.staffmanagementapp.domain.model.LoginToken

/**
 * Defines authentication related operations.
 */
interface AuthRepository {
    /**
     * Performs a login and returns the corresponding token.
     */
    suspend fun login(email: String, password: String): LoginToken
}
