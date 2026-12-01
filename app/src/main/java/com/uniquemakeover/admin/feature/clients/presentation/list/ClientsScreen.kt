package com.uniquemakeover.admin.feature.clients.presentation.list

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.uniquemakeover.admin.core.ui.theme.BlushSurface
import com.uniquemakeover.admin.core.ui.theme.BorderLine
import com.uniquemakeover.admin.core.ui.theme.BrandPrimary
import com.uniquemakeover.admin.core.ui.theme.InputBorder
import com.uniquemakeover.admin.core.ui.theme.SurfaceCard
import com.uniquemakeover.admin.core.ui.theme.TextHeading
import com.uniquemakeover.admin.core.ui.theme.TextMuted
import com.uniquemakeover.admin.core.ui.theme.WarmBackground
import com.uniquemakeover.admin.feature.clients.domain.model.ClientProfile
import com.uniquemakeover.admin.feature.clients.presentation.list.components.ClientRow

private enum class ClientFilterOption(val label: String) {
    ALL("All"),
    REPEAT("Repeat (2+)"),
    HIGH_VALUE("₹1,000+")
}

private const val HIGH_VALUE_THRESHOLD_INR = 1000

data class ClientsActions(
    val onSearchQueryChange: (String) -> Unit = {},
    val onClearSearch: () -> Unit = {},
    val onClientClick: (phone: String) -> Unit = {},
    val onBookFirstVisit: () -> Unit = {}
)

@Composable
fun ClientsRoute(
    viewModel: ClientsViewModel,
    modifier: Modifier = Modifier,
    onClientClick: (phone: String) -> Unit = {},
    onBookFirstVisit: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ClientsScreen(
        uiState = uiState,
        actions = ClientsActions(
            onSearchQueryChange = viewModel::onSearchQueryChange,
            onClearSearch = viewModel::clearSearch,
            onClientClick = onClientClick,
            onBookFirstVisit = onBookFirstVisit
        ),
        modifier = modifier
    )
}

@Composable
fun ClientsScreen(
    uiState: ClientsUiState,
    actions: ClientsActions = ClientsActions(),
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf(ClientFilterOption.ALL) }
    val filteredClients = remember(uiState.clients, selectedFilter) {
        when (selectedFilter) {
            ClientFilterOption.ALL -> uiState.clients
            ClientFilterOption.REPEAT -> uiState.clients.filter { it.totalVisits >= 2 }
            ClientFilterOption.HIGH_VALUE -> uiState.clients.filter { it.totalSpend >= HIGH_VALUE_THRESHOLD_INR }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(WarmBackground)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        ClientsHeader(
            totalClients = filteredClients.size,
            isSearching = uiState.searchQuery.isNotBlank() || selectedFilter != ClientFilterOption.ALL
        )

        Spacer(modifier = Modifier.height(12.dp))

        ClientsSearchBar(
            query = uiState.searchQuery,
            onQueryChange = actions.onSearchQueryChange,
            onClear = actions.onClearSearch
        )

        if (uiState.clients.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            ClientsFilterChipsRow(
                selectedFilter = selectedFilter,
                onSelect = { selectedFilter = it }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        ClientsContent(
            uiState = uiState.copy(clients = filteredClients),
            actions = actions.copy(
                onClearSearch = {
                    selectedFilter = ClientFilterOption.ALL
                    actions.onClearSearch()
                }
            )
        )
    }
}

@Composable
private fun ClientsFilterChipsRow(
    selectedFilter: ClientFilterOption,
    onSelect: (ClientFilterOption) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ClientFilterOption.entries.forEach { option ->
            val selected = option == selectedFilter
            FilterChip(
                selected = selected,
                onClick = { onSelect(option) },
                label = { Text(text = option.label, maxLines = 1) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = BlushSurface,
                    selectedLabelColor = BrandPrimary
                ),
                border = BorderStroke(1.dp, if (selected) BrandPrimary else BorderLine)
            )
        }
    }
}

@Composable
private fun ClientsHeader(
    totalClients: Int,
    isSearching: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Client Directory",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                ),
                color = BrandPrimary
            )
            Text(
                text = "Automated appointment history & profiles",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(BlushSurface)
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            val label = if (isSearching) "$totalClients matches" else "$totalClients Clients"
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = BrandPrimary
            )
        }
    }
}

@Composable
private fun ClientsSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text("Search by name or mobile...", color = TextMuted) },
        leadingIcon = {
            Icon(Icons.Outlined.Search, contentDescription = "Search", tint = BrandPrimary)
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = onClear) {
                    Icon(Icons.Outlined.Close, contentDescription = "Clear search", tint = TextMuted)
                }
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = SurfaceCard,
            unfocusedContainerColor = SurfaceCard,
            focusedBorderColor = BrandPrimary,
            unfocusedBorderColor = InputBorder
        )
    )
}

@Composable
private fun ClientsContent(
    uiState: ClientsUiState,
    actions: ClientsActions,
    modifier: Modifier = Modifier
) {
    when {
        uiState.isLoading -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = BrandPrimary)
            }
        }
        uiState.clients.isEmpty() -> {
            EmptyClientsView(
                query = uiState.searchQuery,
                onClearSearch = actions.onClearSearch,
                onBookFirstVisit = actions.onBookFirstVisit
            )
        }
        else -> {
            ClientsList(clients = uiState.clients, onClientClick = actions.onClientClick)
        }
    }
}

@Composable
private fun ClientsList(
    clients: List<ClientProfile>,
    onClientClick: (phone: String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        items(
            items = clients,
            key = { it.phone }
        ) { profile ->
            ClientRow(
                profile = profile,
                onClick = { onClientClick(profile.phone) }
            )
        }
    }
}

@Composable
private fun EmptyClientsView(
    query: String,
    onClearSearch: () -> Unit,
    onBookFirstVisit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isSearching = query.isNotBlank()
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            Icon(
                imageVector = if (isSearching) Icons.Outlined.SearchOff else Icons.Outlined.People,
                contentDescription = null,
                modifier = Modifier.size(56.dp),
                tint = TextMuted.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (isSearching) "No clients found matching '$query'" else "No clients yet",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = TextHeading
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (isSearching) {
                    "Check spelling or try a different 10-digit number"
                } else {
                    "Clients automatically appear when appointments are booked"
                },
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
            Spacer(modifier = Modifier.height(16.dp))
            if (isSearching) {
                OutlinedButton(onClick = onClearSearch) {
                    Text("Clear Search", color = BrandPrimary)
                }
            } else {
                Button(
                    onClick = onBookFirstVisit,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandPrimary,
                        contentColor = Color.White
                    )
                ) {
                    Text("+ Book First Visit", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
