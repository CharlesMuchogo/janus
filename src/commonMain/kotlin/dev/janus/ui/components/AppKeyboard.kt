package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

internal const val KEYBOARD_DELETE_KEY = "delete"
internal const val KEYBOARD_EMPTY_KEY = ""

internal val KeyboardKeys =
    listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", KEYBOARD_EMPTY_KEY, "0", KEYBOARD_DELETE_KEY)

@Composable
expect fun AppKeyboard(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: (String) -> Unit,
    onDelete: () -> Unit,
)
