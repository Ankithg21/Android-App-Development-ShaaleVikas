package com.shaalevikas.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shaalevikas.app.data.sample.SampleData
import com.shaalevikas.app.domain.model.CompletionFilter
import com.shaalevikas.app.domain.model.NeedFilters
import com.shaalevikas.app.domain.model.SchoolNeed
import com.shaalevikas.app.domain.repository.NeedRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val needs: List<SchoolNeed> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null,
    val isDemoData: Boolean = false,
    val filters: NeedFilters = NeedFilters()
) {
    val filteredNeeds: List<SchoolNeed>
        get() = needs.filter { need ->
            val queryMatch = filters.query.isBlank() ||
                need.title.contains(filters.query, ignoreCase = true) ||
                need.description.contains(filters.query, ignoreCase = true) ||
                need.category.contains(filters.query, ignoreCase = true)
            val categoryMatch = filters.category == "All" || need.category == filters.category
            val statusMatch = filters.status == "All" || need.status == filters.status
            val completionMatch = when (filters.completion) {
                CompletionFilter.All -> true
                CompletionFilter.Starting -> need.progressPercentage in 0.0..25.0
                CompletionFilter.Growing -> need.progressPercentage > 25.0 && need.progressPercentage < 75.0
                CompletionFilter.NearlyDone -> need.progressPercentage >= 75.0
            }
            queryMatch && categoryMatch && statusMatch && completionMatch
        }
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val needRepository: NeedRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadNeeds()
        viewModelScope.launch {
            needRepository.observeNeedChanges().collect {
                loadNeeds(showLoading = false)
            }
        }
    }

    fun loadNeeds(showLoading: Boolean = true) {
        viewModelScope.launch {
            if (showLoading) _uiState.update { it.copy(isLoading = true, error = null) }
            needRepository.getNeeds()
                .onSuccess { needs ->
                    _uiState.update {
                        it.copy(
                            needs = needs.ifEmpty { SampleData.needs },
                            isLoading = false,
                            error = null,
                            isDemoData = needs.isEmpty()
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            needs = SampleData.needs,
                            isLoading = false,
                            error = throwable.message ?: "Showing sample data until Supabase is reachable.",
                            isDemoData = true
                        )
                    }
                }
        }
    }

    fun updateQuery(query: String) {
        _uiState.update { it.copy(filters = it.filters.copy(query = query)) }
    }

    fun updateCategory(category: String) {
        _uiState.update { it.copy(filters = it.filters.copy(category = category)) }
    }

    fun updateStatus(status: String) {
        _uiState.update { it.copy(filters = it.filters.copy(status = status)) }
    }

    fun updateCompletion(filter: CompletionFilter) {
        _uiState.update { it.copy(filters = it.filters.copy(completion = filter)) }
    }
}
