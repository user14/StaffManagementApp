package com.puji.staffmanagementapp.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.puji.staffmanagementapp.domain.model.StaffPage

/**
 * DTO describing a paginated staff response.
 */
data class StaffResponseDto(
    val page: Int,
    @SerializedName("total_pages")
    val totalPages: Int,
    val data: List<StaffMemberDto>
) {
    fun toDomain(): StaffPage = StaffPage(
        members = data.map { it.toDomain() },
        page = page,
        totalPages = totalPages
    )
}
