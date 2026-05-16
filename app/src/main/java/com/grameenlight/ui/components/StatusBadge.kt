package com.grameenlight.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.grameenlight.ui.theme.StatusAssigned
import com.grameenlight.ui.theme.StatusBroken
import com.grameenlight.ui.theme.StatusFixed
import com.grameenlight.ui.theme.StatusFlickering
import com.grameenlight.ui.theme.StatusPending
import com.grameenlight.ui.theme.StatusWorking

@Composable
fun StatusBadge(
    status: String,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (status) {
        "Working", "Fixed" -> StatusFixed
        "Broken" -> StatusBroken
        "Flickering" -> StatusFlickering
        "Pending" -> StatusPending
        "Assigned" -> StatusAssigned
        else -> StatusPending
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor.copy(alpha = 0.15f))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(
            text = status,
            style = MaterialTheme.typography.labelMedium,
            color = backgroundColor
        )
    }
}
