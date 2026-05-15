package com.shaalevikas.app.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shaalevikas.app.presentation.components.EmptyState
import com.shaalevikas.app.presentation.components.ErrorBanner
import com.shaalevikas.app.presentation.components.LoadingState
import com.shaalevikas.app.presentation.components.ScreenGradient
import com.shaalevikas.app.presentation.components.SectionTitle
import com.shaalevikas.app.presentation.components.SupporterRow
import com.shaalevikas.app.presentation.viewmodel.HallOfFameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HallOfFameScreen(
    onBack: () -> Unit,
    viewModel: HallOfFameViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Donor hall of fame") },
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    SectionTitle(
                        title = "Community champions",
                        subtitle = "Ranked by pledged amount, refreshed live as support comes in."
                    )
                }
                item {
                    ErrorBanner(if (uiState.isDemoData) "Showing sample supporters until live pledges are available." else uiState.error)
                }
                if (uiState.isLoading) {
                    item { LoadingState("Loading supporters") }
                } else if (uiState.supporters.isEmpty()) {
                    item {
                        EmptyState(
                            title = "No supporters yet",
                            message = "Pledges will appear here as alumni support school needs.",
                            icon = Icons.Rounded.EmojiEvents
                        )
                    }
                } else {
                    itemsIndexed(uiState.supporters, key = { _, item -> item.pledge.id }) { index, supporter ->
                        SupporterRow(supporter = supporter, rank = index + 1)
                    }
                }
            }
        }
    }
}
