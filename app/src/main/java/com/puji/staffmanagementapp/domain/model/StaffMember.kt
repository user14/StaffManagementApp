package com.puji.staffmanagementapp.domain.model

/**
 * Represents an individual staff member within the directory.
 */
data class StaffMember(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val email: String,
    val avatarUrl: String
) {
    val fullName: String
        get() = "$firstName $lastName"
}
