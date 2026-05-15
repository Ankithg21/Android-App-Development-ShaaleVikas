package com.shaalevikas.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shaalevikas.app.data.sample.SampleData
import com.shaalevikas.app.domain.model.SchoolNeed
import com.shaalevikas.app.domain.repository.NeedRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GalleryUiState(
    val needs: List<SchoolNeed> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null,
    val selectedImageUrl: String? = null
)

@HiltViewModel
class GalleryViewModel @Inject constructor(
    private val needRepository: NeedRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(GalleryUiState())
    val uiState: StateFlow<GalleryUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            needRepository.getNeeds()
                .onSuccess { needs -> _uiState.update { it.copy(needs = needs, isLoading = false) } }
                .onFailure { throwable -> _uiState.update { it.copy(needs = SampleData.needs, isLoading = false, error = throwable.message) } }
        }
    }

    fun selectImage(url: String?) {
        _uiState.update { it.copy(selectedImageUrl = url) }
    }
}
