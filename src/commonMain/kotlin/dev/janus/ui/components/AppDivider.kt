package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
expect fun AppDivider(
    modifier: Modifier = Modifier,
    startIndent: Dp = 16.dp,
)
