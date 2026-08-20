package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppCheckBox(
    modifier: Modifier = Modifier,
    text: String,
    isSelected: Boolean,
    onCheckChange: (Boolean) -> Unit,
)
