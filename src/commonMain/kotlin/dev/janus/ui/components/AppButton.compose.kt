package dev.janus.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
internal fun ComposeAppButton(
    text: String,
    enabled: Boolean,
    loading: Boolean,
    loadingText: String,
    style: AppButtonStyle,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    Button(
        enabled = enabled,
        shape = MaterialTheme.shapes.large,
        colors =
            when (style) {
                AppButtonStyle.PRIMARY -> ButtonDefaults.buttonColors()
                AppButtonStyle.SECONDARY ->
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        contentColor = MaterialTheme.colorScheme.onBackground,
                    )
                AppButtonStyle.DESTRUCTIVE ->
                    ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.error,
                    )
            },
        onClick = onClick,
        modifier = modifier.padding(vertical = 10.dp).fillMaxWidth().height(54.dp),
    ) {
        if (loading) {
            AppButtonLoadingContent(label = loadingText)
        } else {
            Text(text)
        }
    }
}
