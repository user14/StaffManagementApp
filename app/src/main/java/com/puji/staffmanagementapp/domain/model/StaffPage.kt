package com.puji.staffmanagementapp.domain.model

/**
 * Page of staff members fetched from the remote API.
 */
data class StaffPage(
    val members: List<StaffMember>,
    val page: Int,
    val totalPages: Int
) {
    val isLastPage: Boolean
        get() = page >= totalPages
}
