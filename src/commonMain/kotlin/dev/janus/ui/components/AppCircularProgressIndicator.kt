package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
expect fun AppCircularProgressIndicator(
    modifier: Modifier = Modifier,
    size: Dp = 28.dp,
)
