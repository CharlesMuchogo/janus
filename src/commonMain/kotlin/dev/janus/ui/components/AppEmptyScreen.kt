package dev.janus.ui.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppEmptyScreen(
    modifier: Modifier = Modifier.fillMaxSize(),
    message: String = "Empty. Come back later",
    icon: AppIcon = AppIcon.WALLET,
    tone: AppTone = AppTone.NEUTRAL,
    actionLabel: String? = null,
    onAction: () -> Unit = {},
)
