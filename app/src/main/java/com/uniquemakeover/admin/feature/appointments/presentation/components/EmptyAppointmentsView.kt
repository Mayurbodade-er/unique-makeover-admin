package com.uniquemakeover.admin.feature.appointments.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.uniquemakeover.admin.core.ui.theme.BrandPrimary
import com.uniquemakeover.admin.core.ui.theme.LuxuryGold
import com.uniquemakeover.admin.core.ui.theme.TextMuted
import com.uniquemakeover.admin.core.ui.theme.TextPrimary

private const val ICON_SIZE_DP = 56
private const val BUTTON_HEIGHT_DP = 48

@Composable
fun EmptyAppointmentsView(
    onClearFilters: () -> Unit,
    modifier: Modifier = Modifier,
    hasActiveFilter: Boolean = true,
    onBookAppointment: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.DateRange,
            contentDescription = null,
            tint = LuxuryGold,
            modifier = Modifier.size(ICON_SIZE_DP.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = if (hasActiveFilter) "No appointments found" else "No appointments yet",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = if (hasActiveFilter) {
                "Try adjusting your search query or switching tabs."
            } else {
                "Book a slot for a walk-in or returning client in seconds."
            },
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        EmptyAppointmentsAction(
            hasActiveFilter = hasActiveFilter,
            onClearFilters = onClearFilters,
            onBookAppointment = onBookAppointment
        )
    }
}

@Composable
private fun EmptyAppointmentsAction(
    hasActiveFilter: Boolean,
    onClearFilters: () -> Unit,
    onBookAppointment: () -> Unit
) {
    if (hasActiveFilter) {
        OutlinedButton(
            onClick = onClearFilters,
            modifier = Modifier.height(BUTTON_HEIGHT_DP.dp)
        ) {
            Text(
                text = "Clear Filters",
                color = BrandPrimary,
                fontWeight = FontWeight.SemiBold
            )
        }
    } else {
        Button(
            onClick = onBookAppointment,
            colors = ButtonDefaults.buttonColors(
                containerColor = BrandPrimary,
                contentColor = Color.White
            ),
            modifier = Modifier.height(BUTTON_HEIGHT_DP.dp)
        ) {
            Text(
                text = "+ Book Appointment",
                fontWeight = FontWeight.Bold
            )
        }
    }
}
