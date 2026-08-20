package dev.janus.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

/**
 * Shown when the app forgot to register a native renderer for a component (see
 * [NativeComponentRenderers]) instead of crashing at first use.
 */
@Composable
internal fun MissingRendererPlaceholder(
    modifier: Modifier,
    componentName: String,
) {
    Text(
        text = "$componentName renderer not registered",
        color = Color.Red,
        style = MaterialTheme.typography.labelSmall,
        modifier = modifier,
    )
}
