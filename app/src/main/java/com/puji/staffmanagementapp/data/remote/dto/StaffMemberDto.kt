package com.puji.staffmanagementapp.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.puji.staffmanagementapp.domain.model.StaffMember

/**
 * DTO representing a staff member as returned by the API.
 */
data class StaffMemberDto(
    val id: Int,
    @SerializedName("email")
    val email: String,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("last_name")
    val lastName: String,
    @SerializedName("avatar")
    val avatar: String
) {
    fun toDomain(): StaffMember = StaffMember(
        id = id,
        firstName = firstName,
        lastName = lastName,
        email = email,
        avatarUrl = avatar
    )
}
