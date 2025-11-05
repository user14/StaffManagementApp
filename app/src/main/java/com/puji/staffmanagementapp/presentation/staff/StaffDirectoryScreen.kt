package com.puji.staffmanagementapp.presentation.staff

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.puji.staffmanagementapp.presentation.components.ErrorDialog
import com.puji.staffmanagementapp.presentation.components.LoadingView
import com.puji.staffmanagementapp.presentation.components.UserCard
import kotlinx.coroutines.flow.distinctUntilChanged

/**
 * Staff directory screen with infinite scroll pagination.
 */
@Composable
fun StaffDirectoryScreen(
    viewModel: StaffDirectoryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val listState = rememberLazyListState()

    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .distinctUntilChanged()
            .collect { index ->
                val currentState = viewModel.uiState.value
                val shouldLoadMore = index != null &&
                    index >= currentState.staff.size - 3 &&
                    !currentState.isEndReached
                if (shouldLoadMore) {
                    viewModel.loadMore()
                }
            }
    }

    uiState.errorMessage?.let { errorMessage ->
        val isListEmpty = uiState.staff.isEmpty()
        ErrorDialog(
            message = errorMessage,
            onDismiss = { viewModel.clearError() },
            onRetry = {
                viewModel.clearError()
                if (isListEmpty) {
                    viewModel.loadInitial()
                } else {
                    viewModel.loadMore()
                }
            }
        )
    }

    if (uiState.isInitialLoading && uiState.staff.isEmpty()) {
        LoadingView(message = "Loading staff members…")
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Token",
                style = MaterialTheme.typography.labelLarge
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = uiState.token,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(24.dp))
            if (uiState.staff.isEmpty()) {
                Column(
                    modifier = Modifier
                        .weight(1f, fill = true)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "No staff members available.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            } else {
                LazyColumn(
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .weight(1f, fill = true)
                        .fillMaxWidth()
                ) {
                    items(uiState.staff, key = { it.id }) { member ->
                        UserCard(
                            member = member,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    if (uiState.isAppending) {
                        item {
                            LinearProgressIndicator(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
