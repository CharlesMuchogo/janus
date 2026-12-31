package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun AppSnackbar(
    message: String?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    alignBottom: Boolean = false,
    durationMillis: Long = 4_000,
) {
    val currentOnDismiss by rememberUpdatedState(onDismiss)
    if (message != null) {
        LaunchedEffect(message, isError) {
            delay(durationMillis.milliseconds)
            currentOnDismiss()
        }
    }
    PlatformSnackbar(
        message = message,
        isError = isError,
        alignBottom = alignBottom,
        onDismiss = onDismiss,
        modifier = modifier,
    )
}

@Composable
internal expect fun PlatformSnackbar(
    message: String?,
    isError: Boolean,
    alignBottom: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier,
)
