package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppListLoading(
    modifier: Modifier = Modifier,
    rows: Int = 8,
)
