package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

enum class AppTitleStyle {
    LARGE,
    SECTION,
    GROUP,
    TOP_BAR,
}

@Composable
expect fun AppTitle(
    text: String,
    modifier: Modifier = Modifier,
    style: AppTitleStyle = AppTitleStyle.SECTION,
    actionLabel: String? = null,
    onAction: () -> Unit = {},
)
