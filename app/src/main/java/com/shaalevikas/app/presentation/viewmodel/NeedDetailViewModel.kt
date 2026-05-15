package com.shaalevikas.app.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shaalevikas.app.data.sample.SampleData
import com.shaalevikas.app.domain.model.PledgeWithUser
import com.shaalevikas.app.domain.model.SchoolNeed
import com.shaalevikas.app.domain.repository.NeedRepository
import com.shaalevikas.app.domain.repository.PledgeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NeedDetailUiState(
    val need: SchoolNeed? = null,
    val supporters: List<PledgeWithUser> = emptyList(),
    val isLoading: Boolean = true,
    val isPledging: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null,
    val isDemoData: Boolean = false
)

@HiltViewModel
class NeedDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val needRepository: NeedRepository,
    private val pledgeRepository: PledgeRepository
) : ViewModel() {
    private val needId: String = checkNotNull(savedStateHandle["needId"])

    private val _uiState = MutableStateFlow(NeedDetailUiState())
    val uiState: StateFlow<NeedDetailUiState> = _uiState.asStateFlow()

    init {
        load()
        viewModelScope.launch {
            pledgeRepository.observePledgeChanges().collect { load(showLoading = false) }
        }
        viewModelScope.launch {
            needRepository.observeNeedChanges().collect { load(showLoading = false) }
        }
    }

    fun load(showLoading: Boolean = true) {
        viewModelScope.launch {
            if (showLoading) _uiState.update { it.copy(isLoading = true, error = null) }
            val needResult = needRepository.getNeed(needId)
            val supportersResult = pledgeRepository.getPledgesForNeed(needId)

            val fallbackNeed = SampleData.needs.firstOrNull { it.id == needId }
            val fallbackSupporters = SampleData.pledges.filter { it.pledge.needId == needId }
            _uiState.update {
                it.copy(
                    need = needResult.getOrNull() ?: fallbackNeed,
                    supporters = supportersResult.getOrNull().orEmpty().ifEmpty { fallbackSupporters },
                    isLoading = false,
                    error = needResult.exceptionOrNull()?.message ?: supportersResult.exceptionOrNull()?.message,
                    isDemoData = needResult.isFailure || supportersResult.isFailure
                )
            }
        }
    }

    fun pledge(amount: String, message: String) {
        val parsed = amount.toDoubleOrNull()
        if (parsed == null || parsed <= 0) {
            _uiState.update { it.copy(error = "Enter a valid pledge amount.") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isPledging = true, error = null, successMessage = null) }
            pledgeRepository.pledgeSupport(needId, parsed, message)
                .onSuccess {
                    _uiState.update { state -> state.copy(successMessage = "Your pledge has been recorded.") }
                    load(showLoading = false)
                }
                .onFailure { throwable ->
                    _uiState.update { state -> state.copy(error = throwable.message ?: "Unable to pledge support.") }
                }
            _uiState.update { it.copy(isPledging = false) }
        }
    }

    fun clearMessages() {
        _uiState.update { it.copy(error = null, successMessage = null) }
    }
}
