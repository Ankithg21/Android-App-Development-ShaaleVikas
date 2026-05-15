package com.shaalevikas.app.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.shaalevikas.app.presentation.components.EmptyState
import com.shaalevikas.app.presentation.components.ErrorBanner
import com.shaalevikas.app.presentation.components.LoadingState
import com.shaalevikas.app.presentation.components.ProgressBlock
import com.shaalevikas.app.presentation.components.ScreenGradient
import com.shaalevikas.app.presentation.components.SectionTitle
import com.shaalevikas.app.presentation.components.SmallMetric
import com.shaalevikas.app.presentation.components.StatusBadge
import com.shaalevikas.app.presentation.components.SupporterRow
import com.shaalevikas.app.presentation.viewmodel.NeedDetailViewModel
import com.shaalevikas.app.utils.toFriendlyDate
import com.shaalevikas.app.utils.toRupees

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NeedDetailScreen(
    onBack: () -> Unit,
    viewModel: NeedDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showPledgeDialog by remember { mutableStateOf(false) }

    if (showPledgeDialog) {
        PledgeDialog(
            isLoading = uiState.isPledging,
            onDismiss = { showPledgeDialog = false },
            onPledge = { amount, message ->
                showPledgeDialog = false
                viewModel.pledge(amount, message)
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Need details") },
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
            if (uiState.isLoading) {
                LoadingState("Loading details")
                return@ScreenGradient
            }
            val need = uiState.need
            if (need == null) {
                EmptyState("Need unavailable", "This need could not be found.")
                return@ScreenGradient
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    if (!need.imageUrl.isNullOrBlank()) {
                        AsyncImage(
                            model = need.imageUrl,
                            contentDescription = need.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16 / 10f)
                                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                        )
                    }
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(need.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                                Text(need.category, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                            }
                            StatusBadge(need.status)
                        }
                        Text(need.description, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            "Created ${need.createdAt.toFriendlyDate()}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                item {
                    Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.surface) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                SmallMetric("Cost estimate", need.costEstimate.toRupees())
                                SmallMetric("Collected", need.amountCollected.toRupees(), MaterialTheme.colorScheme.secondary)
                                SmallMetric("Supporters", uiState.supporters.size.toString(), MaterialTheme.colorScheme.tertiary)
                            }
                            ProgressBlock(need.safeProgress, "Project progress")
                            Button(
                                onClick = { showPledgeDialog = true },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Rounded.Favorite, contentDescription = null)
                                Text("Pledge Support", modifier = Modifier.padding(start = 8.dp))
                            }
                        }
                    }
                }
                item {
                    ErrorBanner(uiState.successMessage ?: uiState.error)
                }
                item {
                    SectionTitle("Impact photos", "Before and after views keep everyone aligned.")
                }
                item {
                    BeforeAfterImages(before = need.beforeImageUrl, after = need.afterImageUrl)
                }
                item {
                    SectionTitle(
                        "Supporters and messages",
                        "${uiState.supporters.size} community members have pledged support."
                    )
                }
                if (uiState.supporters.isEmpty()) {
                    item {
                        EmptyState(
                            title = "No pledges yet",
                            message = "Be the first supporter for this need.",
                            icon = Icons.Rounded.Groups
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

@Composable
private fun BeforeAfterImages(before: String?, after: String?) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        ImagePanel(label = "Before", url = before, modifier = Modifier.weight(1f))
        ImagePanel(label = "After", url = after, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ImagePanel(label: String, url: String?, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column {
            if (url.isNullOrBlank()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.1f)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Awaiting photo", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                AsyncImage(
                    model = url,
                    contentDescription = label,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.1f)
                )
            }
            Text(
                label,
                modifier = Modifier.padding(10.dp),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun PledgeDialog(
    isLoading: Boolean,
    onDismiss: () -> Unit,
    onPledge: (String, String) -> Unit
) {
    var amount by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Pledge support") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Pledge amount") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Support message") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onPledge(amount, message) },
                enabled = !isLoading,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.heightIn(min = 44.dp)
            ) {
                Text("Pledge")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
