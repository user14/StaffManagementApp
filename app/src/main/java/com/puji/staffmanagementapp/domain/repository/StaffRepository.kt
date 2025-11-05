package com.puji.staffmanagementapp.domain.repository

import com.puji.staffmanagementapp.domain.model.StaffPage

/**
 * Defines operations for retrieving staff information.
 */
interface StaffRepository {
    /**
     * Retrieves staff members for the requested page.
     */
    suspend fun getStaffPage(page: Int): StaffPage
}
