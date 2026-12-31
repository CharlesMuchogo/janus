package dev.janus.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun ComposeAppFilterChip(
    modifier: Modifier,
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val contentColor = if (isSelected) colors.onBackground else colors.mutedText
    OutlinedButton(
        border = BorderStroke(width = 2.dp, color = if (isSelected) colors.primary else colors.hairline),
        colors =
            ButtonDefaults.outlinedButtonColors(
                containerColor = if (isSelected) colors.primaryContainer else colors.surfaceVariant,
                contentColor = contentColor,
            ),
        onClick = onClick,
        modifier = modifier,
    ) {
        Text(text = text, style = MaterialTheme.typography.titleSmall, color = contentColor)
    }
}
