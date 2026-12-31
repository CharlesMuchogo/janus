package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType

enum class AppCodeTextFieldStyle {
    BOX,
    CIRCLE,
}

internal fun sanitizeCode(
    input: String,
    length: Int,
    digitsOnly: Boolean,
): String = input.filter { !digitsOnly || it.isDigit() }.take(length)

internal val KeyboardType.isNumeric: Boolean
    get() = this == KeyboardType.Number || this == KeyboardType.NumberPassword

@Composable
fun AppCodeTextField(
    value: String,
    length: Int,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    obscureText: Boolean = false,
    style: AppCodeTextFieldStyle = AppCodeTextFieldStyle.BOX,
    keyboardType: KeyboardType = KeyboardType.NumberPassword,
    onValueChange: (String) -> Unit,
) {
    PlatformCodeTextField(
        value = value,
        length = length,
        modifier = modifier,
        enabled = enabled,
        readOnly = readOnly,
        obscureText = obscureText,
        style = style,
        keyboardType = keyboardType,
        onValueChange = { input ->
            val sanitized = sanitizeCode(input, length, keyboardType.isNumeric)
            if (sanitized != value) onValueChange(sanitized)
        },
    )
}

@Composable
internal expect fun PlatformCodeTextField(
    value: String,
    length: Int,
    modifier: Modifier,
    enabled: Boolean,
    readOnly: Boolean,
    obscureText: Boolean,
    style: AppCodeTextFieldStyle,
    keyboardType: KeyboardType,
    onValueChange: (String) -> Unit,
)
