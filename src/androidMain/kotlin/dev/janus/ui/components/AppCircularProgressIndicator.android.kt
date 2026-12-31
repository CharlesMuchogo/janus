package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
actual fun AppCircularProgressIndicator(
    modifier: Modifier,
    size: Dp,
) {
    ComposeAppCircularProgressIndicator(
        modifier = modifier,
        size = size,
    )
}
