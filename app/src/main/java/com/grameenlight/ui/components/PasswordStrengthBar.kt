package com.grameenlight.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.grameenlight.util.PasswordStrength
import com.grameenlight.util.ValidationUtils

@Composable
fun PasswordStrengthBar(
    password: String,
    modifier: Modifier = Modifier
) {
    if (password.isEmpty()) return

    val strength = ValidationUtils.getPasswordStrength(password)
    val fraction = ValidationUtils.getPasswordStrengthFraction(password)

    val animatedFraction by animateFloatAsState(
        targetValue = fraction,
        label = "strength_animation"
    )

    val color by animateColorAsState(
        targetValue = when (strength) {
            PasswordStrength.WEAK -> Color(0xFFF44336)
            PasswordStrength.MEDIUM -> Color(0xFFFF9800)
            PasswordStrength.STRONG -> Color(0xFF4CAF50)
        },
        label = "color_animation"
    )

    Column(modifier = modifier.fillMaxWidth()) {
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { animatedFraction },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp),
            color = color,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
            strokeCap = StrokeCap.Round
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Password Strength: ${strength.label}",
            style = MaterialTheme.typography.labelSmall,
            color = color
        )
    }
}
