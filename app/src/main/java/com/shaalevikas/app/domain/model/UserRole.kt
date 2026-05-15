package com.shaalevikas.app.domain.model

import com.shaalevikas.app.utils.AppConstants

enum class UserRole(val wireName: String, val label: String) {
    Admin(AppConstants.ROLE_ADMIN, "Admin (Headmaster)"),
    Alumni(AppConstants.ROLE_ALUMNI, "Alumni/User");

    companion object {
        fun fromWire(value: String?): UserRole =
            entries.firstOrNull { it.wireName.equals(value, ignoreCase = true) } ?: Alumni
    }
}
