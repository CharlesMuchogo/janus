package dev.janus.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
internal fun ComposeAppKeyboard(
    modifier: Modifier,
    enabled: Boolean,
    onClick: (String) -> Unit,
    onDelete: () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        KeyboardKeys.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { key ->
                    val isBlank = key == KEYBOARD_EMPTY_KEY
                    Box(
                        modifier =
                            Modifier
                                .weight(1f)
                                .height(56.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable(enabled = enabled && !isBlank) {
                                    if (key == KEYBOARD_DELETE_KEY) onDelete() else onClick(key)
                                }.testTag("app_keyboard_$key"),
                        contentAlignment = Alignment.Center,
                    ) {
                        when {
                            key == KEYBOARD_DELETE_KEY ->
                                Icon(imageVector = Icons.AutoMirrored.Filled.Backspace, contentDescription = "Delete")
                            !isBlank ->
                                Text(
                                    text = key,
                                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Medium),
                                )
                        }
                    }
                }
            }
        }
    }
}
