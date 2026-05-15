package com.shaalevikas.app.presentation.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shaalevikas.app.data.remote.dto.NeedWriteDto
import com.shaalevikas.app.data.sample.SampleData
import com.shaalevikas.app.domain.repository.AuthRepository
import com.shaalevikas.app.domain.repository.NeedRepository
import com.shaalevikas.app.domain.repository.StorageRepository
import com.shaalevikas.app.utils.AppConstants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.roundToInt

data class NeedFormState(
    val editId: String? = null,
    val title: String = "",
    val description: String = "",
    val category: String = AppConstants.categories.first(),
    val costEstimate: String = "",
    val amountCollected: String = "0",
    val status: String = AppConstants.STATUS_OPEN,
    val imageUrl: String? = null,
    val beforeImageUrl: String? = null,
    val afterImageUrl: String? = null
)

data class AdminNeedUiState(
    val needs: List<com.shaalevikas.app.domain.model.SchoolNeed> = emptyList(),
    val form: NeedFormState = NeedFormState(),
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val isUploading: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null,
    val isDemoData: Boolean = false
)

@HiltViewModel
class AdminNeedViewModel @Inject constructor(
    private val needRepository: NeedRepository,
    private val storageRepository: StorageRepository,
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(AdminNeedUiState())
    val uiState: StateFlow<AdminNeedUiState> = _uiState.asStateFlow()

    init {
        loadNeeds()
    }

    fun loadNeeds() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            needRepository.getNeeds()
                .onSuccess { needs -> _uiState.update { it.copy(needs = needs, isLoading = false, isDemoData = false) } }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            needs = SampleData.needs,
                            isLoading = false,
                            isDemoData = true,
                            error = throwable.message ?: "Showing sample needs until Supabase is configured."
                        )
                    }
                }
        }
    }

    fun editNeed(need: com.shaalevikas.app.domain.model.SchoolNeed) {
        _uiState.update {
            it.copy(
                form = NeedFormState(
                    editId = need.id,
                    title = need.title,
                    description = need.description,
                    category = need.category,
                    costEstimate = need.costEstimate.roundToInt().toString(),
                    amountCollected = need.amountCollected.roundToInt().toString(),
                    status = need.status,
                    imageUrl = need.imageUrl,
                    beforeImageUrl = need.beforeImageUrl,
                    afterImageUrl = need.afterImageUrl
                ),
                successMessage = null,
                error = null
            )
        }
    }

    fun clearForm() {
        _uiState.update { it.copy(form = NeedFormState(), error = null, successMessage = null) }
    }

    fun updateForm(transform: (NeedFormState) -> NeedFormState) {
        _uiState.update { it.copy(form = transform(it.form)) }
    }

    fun uploadImage(uri: Uri, target: ImageTarget) {
        viewModelScope.launch {
            _uiState.update { it.copy(isUploading = true, error = null) }
            storageRepository.uploadNeedImage(uri, target.folder)
                .onSuccess { url ->
                    updateForm { form ->
                        when (target) {
                            ImageTarget.Cover -> form.copy(imageUrl = url)
                            ImageTarget.Before -> form.copy(beforeImageUrl = url)
                            ImageTarget.After -> form.copy(afterImageUrl = url)
                        }
                    }
                }
                .onFailure { throwable -> _uiState.update { it.copy(error = throwable.message ?: "Image upload failed.") } }
            _uiState.update { it.copy(isUploading = false) }
        }
    }

    fun saveNeed() {
        viewModelScope.launch {
            val form = _uiState.value.form
            val cost = form.costEstimate.toDoubleOrNull()
            val collected = form.amountCollected.toDoubleOrNull() ?: 0.0
            if (form.title.isBlank() || form.description.isBlank() || cost == null || cost <= 0) {
                _uiState.update { it.copy(error = "Title, description, and a valid cost estimate are required.") }
                return@launch
            }
            _uiState.update { it.copy(isSaving = true, error = null, successMessage = null) }
            val session = authRepository.session.firstOrNull()
            val progress = ((collected / cost) * 100.0).coerceIn(0.0, 100.0)
            val status = if (progress >= 100.0) AppConstants.STATUS_COMPLETED else form.status
            val payload = NeedWriteDto(
                title = form.title.trim(),
                description = form.description.trim(),
                category = form.category,
                costEstimate = cost,
                amountCollected = collected,
                progressPercentage = progress,
                status = status,
                imageUrl = form.imageUrl,
                beforeImageUrl = form.beforeImageUrl,
                afterImageUrl = form.afterImageUrl,
                createdBy = session?.userId
            )
            val result = if (form.editId == null) needRepository.createNeed(payload) else needRepository.updateNeed(form.editId, payload)
            result
                .onSuccess {
                    _uiState.update { state -> state.copy(successMessage = "Need saved successfully.", form = NeedFormState()) }
                    loadNeeds()
                }
                .onFailure { throwable -> _uiState.update { state -> state.copy(error = throwable.message ?: "Unable to save need.") } }
            _uiState.update { it.copy(isSaving = false) }
        }
    }

    fun markCompleted(need: com.shaalevikas.app.domain.model.SchoolNeed) {
        viewModelScope.launch {
            needRepository.updateProgress(need.id, need.costEstimate, 100.0, AppConstants.STATUS_COMPLETED)
                .onSuccess { loadNeeds() }
                .onFailure { throwable -> _uiState.update { it.copy(error = throwable.message ?: "Unable to mark completed.") } }
        }
    }

    fun deleteNeed(id: String) {
        viewModelScope.launch {
            needRepository.deleteNeed(id)
                .onSuccess { loadNeeds() }
                .onFailure { throwable -> _uiState.update { it.copy(error = throwable.message ?: "Unable to delete need.") } }
        }
    }
}

enum class ImageTarget(val folder: String) {
    Cover("needs/cover"),
    Before("needs/before"),
    After("needs/after")
}
