package dev.janus.ui.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppErrorScreen(
    modifier: Modifier = Modifier.fillMaxSize(),
    message: String = "Something went wrong",
    retryLabel: String = "Try again",
    icon: AppIcon = AppIcon.ERROR,
    onRetry: () -> Unit,
)
