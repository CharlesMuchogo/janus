package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
actual fun AppDivider(
    modifier: Modifier,
    startIndent: Dp,
) {
    ComposeAppDivider(
        modifier = modifier,
        startIndent = startIndent,
    )
}
