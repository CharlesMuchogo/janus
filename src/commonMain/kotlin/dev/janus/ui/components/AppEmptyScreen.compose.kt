package dev.janus.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
internal fun ComposeAppEmptyScreen(
    modifier: Modifier,
    message: String,
    icon: AppIcon,
    tone: AppTone,
    actionLabel: String?,
    onAction: () -> Unit,
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
    ) {
        Icon(
            imageVector = icon.toImageVector(),
            contentDescription = null,
            modifier = Modifier.size(96.dp),
            tint =
                if (tone == AppTone.NEUTRAL) {
                    MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f)
                } else {
                    tone.colors(MaterialTheme.colorScheme).content
                },
        )
        Text(
            text = message,
            textAlign = TextAlign.Center,
            maxLines = 2,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
        )
        if (actionLabel != null) {
            Button(shape = MaterialTheme.shapes.extraLarge, onClick = onAction) {
                Text(actionLabel)
            }
        }
    }
}
