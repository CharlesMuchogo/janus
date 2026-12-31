package dev.janus.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
internal fun ComposeAppPromptCard(
    title: String,
    subtitle: String,
    actionLabel: String,
    modifier: Modifier,
    icon: AppIcon,
    tone: AppTone,
    onClose: (() -> Unit)?,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(AppShapes.Group)
                .background(colors.background)
                .pressable(onClick = onClick)
                .padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = if (onClose != null) 4.dp else 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppIconTile(icon = icon, tone = tone)
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = colors.mutedText)
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = colors.primary,
            )
        }
        if (onClose != null) {
            IconButton(onClick = onClose) {
                Icon(
                    imageVector = AppIcon.CLOSE.toImageVector(),
                    contentDescription = "Close",
                    tint = colors.mutedText,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}
