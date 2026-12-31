package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppListLoading(
    modifier: Modifier,
    rows: Int,
) {
    ComposeAppListLoading(
        modifier = modifier,
        rows = rows,
    )
}
