package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

enum class AppButtonStyle {
    PRIMARY,
    SECONDARY,
    DESTRUCTIVE,
}

@Composable
expect fun AppButton(
    text: String = "Submit",
    enabled: Boolean = true,
    loading: Boolean = false,
    loadingText: String = "Submitting....",
    style: AppButtonStyle = AppButtonStyle.PRIMARY,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
)
