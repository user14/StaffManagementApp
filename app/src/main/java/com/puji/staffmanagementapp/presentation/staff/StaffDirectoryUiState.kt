package com.puji.staffmanagementapp.presentation.staff

import com.puji.staffmanagementapp.domain.model.StaffMember

/**
 * Immutable UI state for the staff directory screen.
 */
data class StaffDirectoryUiState(
    val token: String = "",
    val staff: List<StaffMember> = emptyList(),
    val isInitialLoading: Boolean = false,
    val isAppending: Boolean = false,
    val errorMessage: String? = null,
    val nextPage: Int? = 1,
    val isEndReached: Boolean = false
)
