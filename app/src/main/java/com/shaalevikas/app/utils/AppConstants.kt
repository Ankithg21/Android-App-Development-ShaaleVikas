package com.shaalevikas.app.utils

object AppConstants {
    const val SUPABASE_URL = "https://zjydxurghrntlxgdnotk.supabase.co"
    const val SUPABASE_ANON_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InpqeWR4dXJnaHJudGx4Z2Rub3RrIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Nzg3MjU3ODQsImV4cCI6MjA5NDMwMTc4NH0.jvWh6YZCkfiUv30tDtEF5FoX3QaNTUZ-6xCxj3K8TxM"
    const val STORAGE_BUCKET = "need-images"
    const val ROLE_ADMIN = "admin"
    const val ROLE_ALUMNI = "alumni"

    const val STATUS_OPEN = "Open"
    const val STATUS_IN_PROGRESS = "In Progress"
    const val STATUS_COMPLETED = "Completed"

    val categories = listOf(
        "Classroom",
        "Library",
        "Digital Learning",
        "Sanitation",
        "Sports",
        "Scholarship",
        "Drinking Water",
        "Safety"
    )

    val statuses = listOf(STATUS_OPEN, STATUS_IN_PROGRESS, STATUS_COMPLETED)
}
