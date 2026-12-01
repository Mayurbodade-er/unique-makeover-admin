package com.uniquemakeover.admin.feature.settings.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Backup
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Sms
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.uniquemakeover.admin.core.ui.theme.BorderLine
import com.uniquemakeover.admin.core.ui.theme.BrandPrimary
import com.uniquemakeover.admin.core.ui.theme.LuxuryGold
import com.uniquemakeover.admin.core.ui.theme.SurfaceCard
import com.uniquemakeover.admin.core.ui.theme.TextMuted
import com.uniquemakeover.admin.core.ui.theme.TextPrimary
import com.uniquemakeover.admin.core.ui.theme.WarmBackground
import com.uniquemakeover.admin.feature.settings.presentation.sections.AccessControlSection
import com.uniquemakeover.admin.feature.settings.presentation.sections.BrandingSection
import com.uniquemakeover.admin.feature.settings.presentation.sections.CommunicationSection
import com.uniquemakeover.admin.feature.settings.presentation.sections.DataManagementSection
import com.uniquemakeover.admin.feature.settings.presentation.sections.OperationsSection
import com.uniquemakeover.admin.feature.settings.presentation.sections.ReminderTemplateSection

@Composable
fun SettingsRoute(
    viewModel: SettingsViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val actions = remember(viewModel) {
        SettingsActions(
            onSaveBranding = viewModel::saveBranding,
            onSaveOperations = viewModel::saveOperations,
            onSaveCommunication = viewModel::saveCommunication,
            onSaveReminderTemplate = viewModel::saveReminderTemplate,
            onChangePin = viewModel::changePin,
            onExportBackup = viewModel::exportBackup,
            onClearMessages = viewModel::clearMessages
        )
    }
    SettingsScreen(
        uiState = uiState,
        actions = actions,
        modifier = modifier
    )
}

@Composable
fun SettingsScreen(
    uiState: SettingsUiState,
    actions: SettingsActions = SettingsActions(),
    modifier: Modifier = Modifier
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    LaunchedEffect(uiState.successMessage) {
        uiState.successMessage?.let {
            snackbarHostState.showSnackbar(it.asString(context))
            actions.onClearMessages()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = WarmBackground,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = { SettingsTopBar() }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = LuxuryGold
                )
            } else {
                SettingsContent(
                    uiState = uiState,
                    actions = actions
                )
            }
        }
    }
}

private enum class SettingsSectionKey {
    BRANDING,
    SECURITY,
    OPERATIONS,
    COMMUNICATION,
    TEMPLATE,
    BACKUP
}

private data class AccordionHeader(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

@Composable
private fun SettingsContent(
    uiState: SettingsUiState,
    actions: SettingsActions,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var expandedSection by remember { mutableStateOf<SettingsSectionKey?>(null) }
    val toggle: (SettingsSectionKey) -> Unit = { key ->
        expandedSection = if (expandedSection == key) null else key
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SettingsAccordionCard(
            header = AccordionHeader(
                title = "Salon Branding & Identity",
                subtitle = uiState.brandingConfig.shopName,
                icon = Icons.Outlined.Palette
            ),
            expanded = expandedSection == SettingsSectionKey.BRANDING,
            onToggle = { toggle(SettingsSectionKey.BRANDING) }
        ) {
            BrandingSection(
                initialConfig = uiState.brandingConfig,
                onSaveBranding = actions.onSaveBranding,
                errorMessage = uiState.brandingErrorMessage?.asString(context),
                modifier = Modifier.padding(16.dp)
            )
        }

        SettingsAccordionCard(
            header = AccordionHeader(
                title = "Security & Access Control",
                subtitle = "4-digit owner passcode active",
                icon = Icons.Outlined.Lock
            ),
            expanded = expandedSection == SettingsSectionKey.SECURITY,
            onToggle = { toggle(SettingsSectionKey.SECURITY) }
        ) {
            AccessControlSection(
                onChangePin = actions.onChangePin,
                errorMessage = uiState.pinErrorMessage?.asString(context),
                isSuccess = uiState.isChangePinSuccess
            )
        }

        SettingsOperationsAndCommsCards(
            uiState = uiState,
            actions = actions,
            expandedSection = expandedSection,
            onToggle = toggle
        )

        SettingsTemplateAndBackupCards(
            uiState = uiState,
            actions = actions,
            expandedSection = expandedSection,
            onToggle = toggle
        )

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun SettingsOperationsAndCommsCards(
    uiState: SettingsUiState,
    actions: SettingsActions,
    expandedSection: SettingsSectionKey?,
    onToggle: (SettingsSectionKey) -> Unit
) {
    val context = LocalContext.current
    val ops = uiState.operationsConfig

    SettingsAccordionCard(
        header = AccordionHeader(
            title = "Salon Hours, Slots & Staff",
            subtitle = "${ops.openTime} – ${ops.closeTime} · ${ops.slotDurationMinutes} min",
            icon = Icons.Outlined.Schedule
        ),
        expanded = expandedSection == SettingsSectionKey.OPERATIONS,
        onToggle = { onToggle(SettingsSectionKey.OPERATIONS) }
    ) {
        OperationsSection(
            initialConfig = ops,
            onSaveOperations = actions.onSaveOperations,
            errorMessage = uiState.errorMessage?.asString(context)
        )
    }

    SettingsAccordionCard(
        header = AccordionHeader(
            title = "WhatsApp & UPI",
            subtitle = uiState.communicationConfig.merchantUpiId.ifBlank { "Not configured" },
            icon = Icons.Outlined.Forum
        ),
        expanded = expandedSection == SettingsSectionKey.COMMUNICATION,
        onToggle = { onToggle(SettingsSectionKey.COMMUNICATION) }
    ) {
        CommunicationSection(
            initialConfig = uiState.communicationConfig,
            onSaveCommunication = actions.onSaveCommunication,
            errorMessage = uiState.commsErrorMessage?.asString(context)
        )
    }
}

@Composable
private fun SettingsTemplateAndBackupCards(
    uiState: SettingsUiState,
    actions: SettingsActions,
    expandedSection: SettingsSectionKey?,
    onToggle: (SettingsSectionKey) -> Unit
) {
    val context = LocalContext.current

    SettingsAccordionCard(
        header = AccordionHeader(
            title = "WhatsApp Reminder Template",
            subtitle = "Customize 8:00 PM client message",
            icon = Icons.Outlined.Sms
        ),
        expanded = expandedSection == SettingsSectionKey.TEMPLATE,
        onToggle = { onToggle(SettingsSectionKey.TEMPLATE) }
    ) {
        ReminderTemplateSection(
            initialTemplate = uiState.reminderTemplate,
            onSaveTemplate = actions.onSaveReminderTemplate,
            errorMessage = uiState.templateErrorMessage?.asString(context)
        )
    }

    SettingsAccordionCard(
        header = AccordionHeader(
            title = "Database Backup & Recovery",
            subtitle = "Last backup: ${uiState.lastBackup ?: "Never"}",
            icon = Icons.Outlined.Backup
        ),
        expanded = expandedSection == SettingsSectionKey.BACKUP,
        onToggle = { onToggle(SettingsSectionKey.BACKUP) }
    ) {
        DataManagementSection(
            lastBackup = uiState.lastBackup,
            isExporting = uiState.isExportingBackup,
            onExportBackup = actions.onExportBackup
        )
    }
}

@Composable
private fun SettingsAccordionCard(
    header: AccordionHeader,
    expanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCard),
        border = BorderStroke(1.dp, if (expanded) BrandPrimary.copy(alpha = 0.4f) else BorderLine)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = header.icon,
                    contentDescription = null,
                    tint = LuxuryGold,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = header.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = header.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = BrandPrimary
                )
            }
            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    HorizontalDivider(color = BorderLine, thickness = 1.dp)
                    content()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsTopBar() {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = "Salon Settings",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    ),
                    color = BrandPrimary
                )
                Text(
                    text = "Branding, security, hours & backup",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = WarmBackground
        )
    )
}
