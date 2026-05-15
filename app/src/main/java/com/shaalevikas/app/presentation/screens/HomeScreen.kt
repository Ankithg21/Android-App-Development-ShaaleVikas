package com.shaalevikas.app.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shaalevikas.app.domain.model.CompletionFilter
import com.shaalevikas.app.presentation.components.ChoiceChip
import com.shaalevikas.app.presentation.components.EmptyState
import com.shaalevikas.app.presentation.components.ErrorBanner
import com.shaalevikas.app.presentation.components.LoadingState
import com.shaalevikas.app.presentation.components.NeedCard
import com.shaalevikas.app.presentation.components.ScreenGradient
import com.shaalevikas.app.presentation.components.SectionTitle
import com.shaalevikas.app.presentation.viewmodel.AuthViewModel
import com.shaalevikas.app.presentation.viewmodel.HomeViewModel
import com.shaalevikas.app.utils.AppConstants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenDetails: (String) -> Unit,
    onOpenAdmin: () -> Unit,
    onOpenHall: () -> Unit,
    onOpenGallery: () -> Unit,
    onOpenProfile: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val session by authViewModel.session.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Shaale-Vikas", fontWeight = FontWeight.Bold)
                        Text("Building Schools Together", style = MaterialTheme.typography.labelMedium)
                    }
                },
                actions = {
                    IconButton(onClick = viewModel::loadNeeds) {
                        Icon(Icons.Rounded.Sync, contentDescription = "Refresh")
                    }
                    IconButton(onClick = onOpenHall) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = "Donor hall of fame")
                    }
                    IconButton(onClick = onOpenGallery) {
                        Icon(Icons.Rounded.Collections, contentDescription = "Impact gallery")
                    }
                    if (session?.isAdmin == true) {
                        IconButton(onClick = onOpenAdmin) {
                            Icon(Icons.Rounded.AdminPanelSettings, contentDescription = "Admin panel")
                        }
                    }
                    IconButton(onClick = onOpenProfile) {
                        Icon(Icons.Rounded.Person, contentDescription = "Profile")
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
                        title = "School needs dashboard",
                        subtitle = "Transparent priorities from the headmaster, alumni, and local community."
                    )
                }
                item {
                    OutlinedTextField(
                        value = uiState.filters.query,
                        onValueChange = viewModel::updateQuery,
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        label = { Text("Search needs") },
                        singleLine = true
                    )
                }
                item {
                    FilterRow(
                        selected = uiState.filters.category,
                        values = listOf("All") + AppConstants.categories,
                        onSelected = viewModel::updateCategory
                    )
                }
                item {
                    FilterRow(
                        selected = uiState.filters.status,
                        values = listOf("All") + AppConstants.statuses,
                        onSelected = viewModel::updateStatus
                    )
                }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(CompletionFilter.entries) { filter ->
                            ChoiceChip(
                                label = filter.label,
                                selected = uiState.filters.completion == filter,
                                onClick = { viewModel.updateCompletion(filter) }
                            )
                        }
                    }
                }
                item {
                    ErrorBanner(
                        message = when {
                            uiState.isDemoData -> "Showing sample data. Connect Supabase tables to make this live."
                            else -> uiState.error
                        }
                    )
                }
                if (uiState.isLoading) {
                    item { LoadingState("Loading school needs") }
                } else if (uiState.filteredNeeds.isEmpty()) {
                    item {
                        EmptyState(
                            title = "No matching needs",
                            message = "Try a broader search or remove one of the filters."
                        )
                    }
                } else {
                    items(uiState.filteredNeeds, key = { it.id }) { need ->
                        NeedCard(
                            need = need,
                            onPledge = { onOpenDetails(need.id) },
                            onDetails = { onOpenDetails(need.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterRow(selected: String, values: List<String>, onSelected: (String) -> Unit) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(values) { value ->
            ChoiceChip(label = value, selected = selected == value, onClick = { onSelected(value) })
        }
    }
}
