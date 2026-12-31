package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppCheckBox(
    modifier: Modifier,
    text: String,
    isSelected: Boolean,
    onCheckChange: (Boolean) -> Unit,
) {
    ComposeAppCheckBox(
        modifier = modifier,
        text = text,
        isSelected = isSelected,
        onCheckChange = onCheckChange,
    )
}
