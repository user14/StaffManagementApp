package com.puji.staffmanagementapp.core.util

/**
 * Represents a UI-friendly state wrapper describing loading, success, or error outcomes.
 */
sealed class ResultState<out T> {
    data object Loading : ResultState<Nothing>()

    data class Success<T>(val data: T) : ResultState<T>()

    data class Error(
        val message: String,
        val throwable: Throwable? = null
    ) : ResultState<Nothing>()
}
