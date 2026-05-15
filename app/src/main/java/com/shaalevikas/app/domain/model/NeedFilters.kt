package com.shaalevikas.app.domain.model

data class NeedFilters(
    val query: String = "",
    val category: String = "All",
    val status: String = "All",
    val completion: CompletionFilter = CompletionFilter.All
)

enum class CompletionFilter(val label: String) {
    All("All"),
    Starting("0-25%"),
    Growing("25-75%"),
    NearlyDone("75%+")
}
