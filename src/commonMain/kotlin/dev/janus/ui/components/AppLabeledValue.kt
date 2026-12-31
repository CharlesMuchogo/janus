package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppLabeledValue(
    modifier: Modifier = Modifier,
    title: String,
    text: String,
)
