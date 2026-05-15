package com.shaalevikas.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shaalevikas.app.data.sample.SampleData
import com.shaalevikas.app.domain.model.PledgeWithUser
import com.shaalevikas.app.domain.repository.PledgeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HallOfFameUiState(
    val supporters: List<PledgeWithUser> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null,
    val isDemoData: Boolean = false
)

@HiltViewModel
class HallOfFameViewModel @Inject constructor(
    private val pledgeRepository: PledgeRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(HallOfFameUiState())
    val uiState: StateFlow<HallOfFameUiState> = _uiState.asStateFlow()

    init {
        load()
        viewModelScope.launch {
            pledgeRepository.observePledgeChanges().collect { load(showLoading = false) }
        }
    }

    fun load(showLoading: Boolean = true) {
        viewModelScope.launch {
            if (showLoading) _uiState.update { it.copy(isLoading = true, error = null) }
            pledgeRepository.getHallOfFame()
                .onSuccess { supporters -> _uiState.update { it.copy(supporters = supporters, isLoading = false, isDemoData = false) } }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            supporters = SampleData.pledges.sortedByDescending { pledge -> pledge.pledge.pledgedAmount },
                            isLoading = false,
                            error = throwable.message,
                            isDemoData = true
                        )
                    }
                }
        }
    }
}
