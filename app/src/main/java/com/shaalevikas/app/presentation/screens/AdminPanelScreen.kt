package com.shaalevikas.app.presentation.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shaalevikas.app.domain.model.SchoolNeed
import com.shaalevikas.app.presentation.components.ChoiceChip
import com.shaalevikas.app.presentation.components.EmptyState
import com.shaalevikas.app.presentation.components.ErrorBanner
import com.shaalevikas.app.presentation.components.LoadingState
import com.shaalevikas.app.presentation.components.ScreenGradient
import com.shaalevikas.app.presentation.components.SectionTitle
import com.shaalevikas.app.presentation.components.StatusBadge
import com.shaalevikas.app.presentation.viewmodel.AdminNeedViewModel
import com.shaalevikas.app.presentation.viewmodel.ImageTarget
import com.shaalevikas.app.presentation.viewmodel.NeedFormState
import com.shaalevikas.app.utils.AppConstants
import com.shaalevikas.app.utils.toRupees

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    onBack: () -> Unit,
    viewModel: AdminNeedViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var pendingTarget by remember { mutableStateOf(ImageTarget.Cover) }
    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { viewModel.uploadImage(it, pendingTarget) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin panel") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        ScreenGradient(modifier = Modifier.padding(padding)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    SectionTitle(
                        title = if (uiState.form.editId == null) "Add new need" else "Edit need",
                        subtitle = "Keep requests specific, costed, and easy for alumni to verify."
                    )
                }
                item {
                    ErrorBanner(uiState.successMessage ?: uiState.error)
                }
                item {
                    NeedForm(
                        form = uiState.form,
                        isSaving = uiState.isSaving,
                        isUploading = uiState.isUploading,
                        onChange = viewModel::updateForm,
                        onPickImage = { target ->
                            pendingTarget = target
                            imagePicker.launch("image/*")
                        },
                        onSave = viewModel::saveNeed,
                        onClear = viewModel::clearForm
                    )
                }
                item {
                    SectionTitle("Manage posted needs", if (uiState.isDemoData) "Sample needs are visible until Supabase is reachable." else null)
                }
                if (uiState.isLoading) {
                    item { LoadingState("Loading admin data") }
                } else if (uiState.needs.isEmpty()) {
                    item { EmptyState("No needs posted", "Add the first school priority using the form above.") }
                } else {
                    items(uiState.needs, key = { it.id }) { need ->
                        AdminNeedRow(
                            need = need,
                            onEdit = { viewModel.editNeed(need) },
                            onComplete = { viewModel.markCompleted(need) },
                            onDelete = { viewModel.deleteNeed(need.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NeedForm(
    form: NeedFormState,
    isSaving: Boolean,
    isUploading: Boolean,
    onChange: ((NeedFormState) -> NeedFormState) -> Unit,
    onPickImage: (ImageTarget) -> Unit,
    onSave: () -> Unit,
    onClear: () -> Unit
) {
    Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.surface) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = form.title,
                onValueChange = { value -> onChange { it.copy(title = value) } },
                label = { Text("Need title") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = form.description,
                onValueChange = { value -> onChange { it.copy(description = value) } },
                label = { Text("Full description") },
                minLines = 4,
                modifier = Modifier.fillMaxWidth()
            )
            Text("Category", style = MaterialTheme.typography.titleMedium)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AppConstants.categories) { category ->
                    ChoiceChip(
                        label = category,
                        selected = form.category == category,
                        onClick = { onChange { it.copy(category = category) } }
                    )
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = form.costEstimate,
                    onValueChange = { value -> onChange { it.copy(costEstimate = value) } },
                    label = { Text("Cost estimate") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = form.amountCollected,
                    onValueChange = { value -> onChange { it.copy(amountCollected = value) } },
                    label = { Text("Collected") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
            }
            Text("Status", style = MaterialTheme.typography.titleMedium)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AppConstants.statuses) { status ->
                    ChoiceChip(label = status, selected = form.status == status) {
                        onChange { it.copy(status = status) }
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ImageButton("Cover", isUploading) { onPickImage(ImageTarget.Cover) }
                ImageButton("Before", isUploading) { onPickImage(ImageTarget.Before) }
                ImageButton("After", isUploading) { onPickImage(ImageTarget.After) }
            }
            Text(
                listOfNotNull(
                    form.imageUrl?.let { "Cover attached" },
                    form.beforeImageUrl?.let { "Before attached" },
                    form.afterImageUrl?.let { "After attached" }
                ).ifEmpty { listOf("No images attached yet") }.joinToString(" - "),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onSave,
                    enabled = !isSaving,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 46.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(Icons.Rounded.Save, contentDescription = null)
                    Text(if (form.editId == null) "Publish" else "Save", modifier = Modifier.padding(start = 8.dp))
                }
                OutlinedButton(
                    onClick = onClear,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 46.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Clear")
                }
            }
        }
    }
}

@Composable
private fun ImageButton(label: String, disabled: Boolean, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        enabled = !disabled,
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.heightIn(min = 44.dp)
    ) {
        Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = null)
        Text(label, modifier = Modifier.padding(start = 6.dp))
    }
}

@Composable
private fun AdminNeedRow(
    need: SchoolNeed,
    onEdit: () -> Unit,
    onComplete: () -> Unit,
    onDelete: () -> Unit
) {
    Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.surface) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(need.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "${need.category} - ${need.amountCollected.toRupees()} / ${need.costEstimate.toRupees()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                StatusBadge(need.status)
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onEdit, modifier = Modifier.weight(1f), shape = RoundedCornerShape(8.dp)) {
                    Icon(Icons.Rounded.Edit, contentDescription = null)
                    Text("Edit", modifier = Modifier.padding(start = 6.dp))
                }
                OutlinedButton(onClick = onComplete, modifier = Modifier.weight(1f), shape = RoundedCornerShape(8.dp)) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                    Text("Complete", modifier = Modifier.padding(start = 6.dp))
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Rounded.Delete, contentDescription = "Delete need", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
